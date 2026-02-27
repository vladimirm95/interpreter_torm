package rs.raf.tormentor.compiler;

import lombok.RequiredArgsConstructor;
import rs.raf.tormentor.Tormentor;
import rs.raf.tormentor.ast.*;
import rs.raf.tormentor.vm.Blob;
import rs.raf.tormentor.vm.Function;
import rs.raf.tormentor.vm.Instruction;
import rs.raf.tormentor.vm.UpValueMapEntry;

import java.util.IdentityHashMap;

import static rs.raf.tormentor.vm.Instruction.Code.*;

@RequiredArgsConstructor
public class Compiler {
    private final Tormentor tormentor;
    private InTransitionBlob inTransitionBlob = null;

    private int emit(Instruction.Code opcode) {
        return emit(new Instruction(opcode));
    }

    private int emit(Instruction.Code opcode, int arg1) {
        return emit(new Instruction(opcode, arg1));
    }

    private int emit(Instruction instruction) {
        return inTransitionBlob.getCode().addInstruction(instruction);
    }

    public Blob compileInput(StatementList input) {
        assert !(tormentor.hadError() || tormentor.hadRuntimeError());
        assert inTransitionBlob == null;
        var outerBlob = new InTransitionBlob(new Blob(),
                null,
                null,
                inTransitionBlob);
        inTransitionBlob = outerBlob;

        compileBlock(input);
        emit(Instruction.Code.FINISH_OUTER);

        assert inTransitionBlob == outerBlob;
        inTransitionBlob = null;

        assert outerBlob.getMaxLocalDepth() == 0;
        return outerBlob.getCode();
    }

    private void compileBlock(StatementList input) {
        var currentBlob = inTransitionBlob;
        var oldLocalDepth = currentBlob.getLocalDepth();

        for (var statement : input.getStmts())
            compileStatement(statement);

        inTransitionBlob.setLocalDepth(oldLocalDepth);
        assert currentBlob == inTransitionBlob;
    }

    private Instruction declareVariable(Declaration declaration) {
        if (inTransitionBlob.getPreviousBlob() == null) {
            return new Instruction(Instruction.Code.SET_GLOBAL, tormentor.declareGlobal(declaration));
        } else {
            var newVarId = inTransitionBlob.getLocalDepth();
            inTransitionBlob.setLocalDepth(newVarId + 1);
            var oldId = inTransitionBlob.getLocalSlots().put(declaration, newVarId);
            assert oldId == null : "how did you redeclare it??";
            return new Instruction(Instruction.Code.SET_LOCAL, newVarId);
        }
    }

    private int compileFunction(FunctionDecl functionDecl) {
        var function = new Function();
        function.setFunctionDecl(functionDecl);

        var functionBlob = new InTransitionBlob(new Blob(),
                new IdentityHashMap<>(),
                new IdentityHashMap<>(),
                inTransitionBlob);
        inTransitionBlob = functionBlob;
        var newFunctionIndex = tormentor.addFunction(function);

        for (Argument argument : functionDecl.getArgs().getArguments()) {
            declareVariable(argument.getDeclaration());
        }

        compileBlock(functionDecl.getBody());

        emit(Instruction.Code.RETURN_VOID);

        function.setCode(functionBlob.getCode());
        function.setLocalCount(functionBlob.getMaxLocalDepth());

        var upValues = new UpValueMapEntry[functionBlob.getUpValueSlots().size()];
        function.setUpValueMap(upValues);
        functionBlob.getUpValueSlots()
                .values()
                .forEach(s -> { upValues[s.slotNumber()] = s.entry(); });

        /* Pop.  */
        inTransitionBlob = inTransitionBlob.getPreviousBlob();
        return newFunctionIndex;
    }

    private Instruction findLocalInstruction(InTransitionBlob blob, Declaration decl) {
        var locals = blob.getLocalSlots();
        var upvals = blob.getUpValueSlots();
        assert locals != null && upvals != null;

        var local = locals.get(decl);
        if (local != null)
            return new Instruction(Instruction.Code.GET_LOCAL, local);

        var upValue = blob.getUpValueSlots().get(decl);
        if (upValue != null)
            return new Instruction(GET_UPVALUE, upValue.slotNumber());

        var inSuperScope = findLocalInstruction(blob.getPreviousBlob(), decl);
        var upValueSlot = blob.getUpValueSlots().size();

        var upValueME = new UpValueMapEntry(switch (inSuperScope.getOpCode()) {
            case GET_LOCAL -> UpValueMapEntry.UpValueLocation.LOCAL;
            case GET_UPVALUE -> UpValueMapEntry.UpValueLocation.UPVALUE;
            default -> throw new IllegalArgumentException();
        }, Math.toIntExact(inSuperScope.getArg1()));

        var oldSlot = blob.getUpValueSlots()
                .put(decl, new InTransitionBlob.UpValueSlotInfo(upValueSlot, upValueME));
        assert oldSlot == null;
        return new Instruction(GET_UPVALUE, upValueSlot);
    }

    private Instruction getVarInsn(Declaration decl) {
        return tormentor.getGlobalSlot(decl)
                .map(s -> new Instruction(GET_GLOBAL, s))
                .orElseGet(() -> findLocalInstruction(inTransitionBlob, decl));
    }

    private void compileStatement(Statement statement) {
        switch (statement) {
            case ExprStmt exprStmt -> {
                compileExpr(exprStmt.getExpr());
                if (!(exprStmt.getExpr() instanceof IncrementExpr || exprStmt.getExpr() instanceof DecrementExpr)) {
                    emit(POP);
                }
            }
            case PrintStmt printStmt -> {
                printStmt.getArgs().forEach(expr -> {
                    compileExpr(expr); emit(PRINT);
                });
            }
            case ReadStmt readStmt -> {
                var vars = readStmt.getVars();

                for (var variable : vars) {
                    var varInstruction = getVarInsn(variable);
                    emit(READ, varInstruction.getArg1());

                    if (varInstruction.getOpCode() == GET_GLOBAL) {
                        emit(GET_GLOBAL, varInstruction.getArg1());
                    } else if (varInstruction.getOpCode() == GET_LOCAL) {
                        emit(GET_LOCAL, varInstruction.getArg1());
                    }

                    if (varInstruction.getOpCode() == GET_GLOBAL) {
                        emit(SET_GLOBAL, varInstruction.getArg1());
                    } else if (varInstruction.getOpCode() == GET_LOCAL) {
                        emit(SET_LOCAL, varInstruction.getArg1());
                    }
                }
            }

            case ArrayDeclarationStmt arrayDeclarationStmt -> {
                var arrayVarSetter = declareVariable(arrayDeclarationStmt);

                emit(ALLOCATE_ARRAY, arrayDeclarationStmt.getArraySize());

                emit(arrayVarSetter);

                if (arrayDeclarationStmt.getValues() != null && !arrayDeclarationStmt.getValues().isEmpty()) {
                    for (int i = 0; i < arrayDeclarationStmt.getValues().size(); i++) {
                        emit(getVarInsn(arrayDeclarationStmt));

                        emit(PUSH_CONSTANT, i);

                        compileExpr(arrayDeclarationStmt.getValues().get(i));

                        emit(SET_ARRAY_ELEMENT);
                    }
                }
            }

            case IncrementStmt incrementStmt -> {
                var loadInstruction = getVarInsn(incrementStmt.getDeName());
                emit(loadInstruction.getOpCode(), loadInstruction.getArg1());

                compileExpr(incrementStmt.getValue());

                emit(ADD);

                if (loadInstruction.getOpCode() == GET_GLOBAL) {
                    emit(SET_GLOBAL, loadInstruction.getArg1());
                } else if (loadInstruction.getOpCode() == GET_LOCAL) {
                    emit(SET_LOCAL, loadInstruction.getArg1());
                }
            }
            case DecrementStmt decrementStmt -> {
                var loadInstruction = getVarInsn(decrementStmt.getDeName());
                emit(loadInstruction.getOpCode(), loadInstruction.getArg1());

                compileExpr(decrementStmt.getValue());

                emit(SUBTRACT);

                if (loadInstruction.getOpCode() == GET_GLOBAL) {
                    emit(SET_GLOBAL, loadInstruction.getArg1());
                } else if (loadInstruction.getOpCode() == GET_LOCAL) {
                    emit(SET_LOCAL, loadInstruction.getArg1());
                }
            }
            case ReturnStmt returnStmt -> {
                if (returnStmt.getValue() != null) {
                    compileExpr(returnStmt.getValue());
                    emit(RETURN);
                } else
                    emit(RETURN_VOID);
            }

            case FunctionDecl functionDeclaration -> {
                var newVarSetter = declareVariable(functionDeclaration);
                var fnId = compileFunction(functionDeclaration);
                emit(BUILD_CLOSURE, fnId);
                emit(newVarSetter);
            }

            case ArrayInitializationStmt arrayInitializationStmt -> {
                var arrayVariable = getVarInsn(arrayInitializationStmt.getVarName());

                emit(ALLOCATE_ARRAY, Integer.parseInt(arrayInitializationStmt.getIndex()));

                emit(arrayVariable);

                if (arrayInitializationStmt.getValues() != null && !arrayInitializationStmt.getValues().isEmpty()) {
                    for (int i = 0; i < arrayInitializationStmt.getValues().size(); i++) {
                        compileExpr(arrayInitializationStmt.getValues().get(i));

                        emit(PUSH_CONSTANT, i);

                        emit(SET_ARRAY_ELEMENT);
                    }
                }
            }

            case InitializationStmt initializationStmt -> {
                var variable = getVarInsn(initializationStmt.getName());
                compileExpr(initializationStmt.getValue());
                if (variable.getOpCode() == GET_GLOBAL) {
                    emit(SET_GLOBAL, variable.getArg1());
                } else if (variable.getOpCode() == GET_LOCAL) {
                    emit(SET_LOCAL, variable.getArg1());
                }
            }

            case IfStmt ifStmt -> {
                compileExpr(ifStmt.getCondition());

                int jumpIfFalseAddress = emit(JUMP_IF_FALSE, 0);

                for (Statement stmt : ifStmt.getBody()) {
                    compileStatement(stmt);
                }

                int endOfIfAddress = inTransitionBlob.getCode().code().size();
                inTransitionBlob.getCode().code().get(jumpIfFalseAddress).setArg1(endOfIfAddress);
            }


            case WhileStmt whileStmt -> {
                int conditionStartAddress = inTransitionBlob.getCode().code().size();

                compileExpr(whileStmt.getCondition());

                int jumpIfFalseAddress = emit(JUMP_IF_FALSE, 0);

                for (Statement stmt : whileStmt.getBody()) {
                    compileStatement(stmt);
                }

                emit(JUMP, conditionStartAddress);

                int loopEndAddress = inTransitionBlob.getCode().code().size();
                inTransitionBlob.getCode().code().get(jumpIfFalseAddress).setArg1(loopEndAddress);
            }

            case ForStmt forStmt -> {
                if (forStmt.getDeclaration() != null) {
                    compileStatement(forStmt.getDeclaration());
                }

                int loopStartAddress = inTransitionBlob.getCode().code().size();

                int jumpIfFalseAddress = -1;
                if (forStmt.getExpr1() != null) {
                    compileExpr(forStmt.getExpr1());
                    jumpIfFalseAddress = emit(JUMP_IF_FALSE, 0);
                }

                for (Statement stmt : forStmt.getBody()) {
                    compileStatement(stmt);
                }

                if (forStmt.getExpr2() != null) {
                    compileExpr(forStmt.getExpr2());
                }

                emit(JUMP, loopStartAddress);

                if (jumpIfFalseAddress != -1) {
                    int loopEndAddress = inTransitionBlob.getCode().code().size();
                    inTransitionBlob.getCode().code().get(jumpIfFalseAddress).setArg1(loopEndAddress);
                }
            }


            case Declaration decl -> {
                var newVarSetter = declareVariable(decl);
                compileExpr(decl.getValue());
                emit(newVarSetter);
            }

            case StatementList block -> {
                compileBlock(block);
            }

            default -> throw new IllegalArgumentException();
        }
    }

    private void compileExpr(Expr expr) {
        switch (expr) {
            case ErrorExpr ignored -> throw new IllegalStateException();
            case FunctionCall call -> {
                compileExpr(call.getFunction());
                call.getArgs().forEach(this::compileExpr);
                emit(FUNCTION_CALL, call.getArgs().size());
            }
            case VarRef var -> emit(getVarInsn(var.getVariable()));
            case BoolVal boolVal -> {
                var constantBool = inTransitionBlob.getCode().constantTable().size();
                inTransitionBlob.getCode().constantTable().add(boolVal.getValue());
                emit(PUSH_CONSTANT, constantBool);
            }
            case StringLit stringLit -> {
                var constantString = inTransitionBlob.getCode().constantTable().size();
                inTransitionBlob.getCode().constantTable().add(stringLit.getValue());
                emit(PUSH_CONSTANT, constantString);
            }
            case NumberLit numLit -> {
                var constantNumber = inTransitionBlob.getCode().constantTable().size();
                inTransitionBlob.getCode().constantTable().add(numLit.getValue());
                emit(PUSH_CONSTANT, constantNumber);
            }
            case IncrementExpr incrementExpr -> {
                var loadInstruction = getVarInsn(incrementExpr.getVarName());
                emit(loadInstruction.getOpCode(), loadInstruction.getArg1());

                var constantOneIndex = inTransitionBlob.getCode().constantTable().size();
                inTransitionBlob.getCode().constantTable().add(1.0);
                emit(PUSH_CONSTANT, constantOneIndex);

                emit(ADD);

                if (loadInstruction.getOpCode() == GET_GLOBAL) {
                    emit(SET_GLOBAL, loadInstruction.getArg1());
                } else if (loadInstruction.getOpCode() == GET_LOCAL) {
                    emit(SET_LOCAL, loadInstruction.getArg1());
                }
            }
            case DecrementExpr decrementExpr -> {
                var loadInstruction = getVarInsn(decrementExpr.getVarName());
                emit(loadInstruction.getOpCode(), loadInstruction.getArg1());

                var constantOneIndex = inTransitionBlob.getCode().constantTable().size();
                inTransitionBlob.getCode().constantTable().add(1.0);
                emit(PUSH_CONSTANT, constantOneIndex);

                emit(SUBTRACT);

                if (loadInstruction.getOpCode() == GET_GLOBAL) {
                    emit(SET_GLOBAL, loadInstruction.getArg1());
                } else if (loadInstruction.getOpCode() == GET_LOCAL) {
                    emit(SET_LOCAL, loadInstruction.getArg1());
                }
            }
            case ArrayAccessExpr arrayAccessExpr -> {
                var arrayVar = getVarInsn(arrayAccessExpr.getVarName());
                emit(arrayVar.getOpCode(), arrayVar.getArg1());
                compileExpr(arrayAccessExpr.getIndex());
            }
            case Expr binaryExpr -> {
                /* Must not be a subclass.  */
                assert binaryExpr.getClass() == Expr.class;
                compileExpr(binaryExpr.getLhs());
                compileExpr(binaryExpr.getRhs());
                emit(switch (binaryExpr.getOperation()) {
                    case ADD -> ADD;
                    case DIV -> DIVIDE;
                    case MUL -> MULTIPLY;
                    case SUB -> SUBTRACT;
                    case POW -> RAISE;
                    case AND -> AND;
                    case OR -> OR;
                    case NOT -> NOT;
                    case LESS -> LESS;
                    case GREATER -> GREATER;
                    case GREATER_EQUAL -> GREATER_EQUAL;
                    case LESS_EQUAL -> LESS_EQUAL;
                    case EQUAL_TO -> EQUAL_TO;
                    case NOT_EQUAL_TO -> NOT_EQUAL_TO;
                    default -> throw new IllegalArgumentException();
                });
            }
        }
    }
}
