package rs.raf.tormentor;

import org.antlr.v4.runtime.ANTLRErrorListener;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import lombok.*;
import rs.raf.tormentor.ast.*;
import rs.raf.tormentor.vm.Blob;
import rs.raf.tormentor.vm.Function;

import java.io.PrintStream;
import java.util.*;

@Getter
@Setter
public class Tormentor {
    @Getter(AccessLevel.NONE)
    private boolean hadError = false;
    @Getter(AccessLevel.NONE)
    private boolean hadRuntimeError = false;

    public boolean hadError() {
        return hadError;
    }

    public boolean hadRuntimeError() {
        return hadRuntimeError;
    }

    public ANTLRErrorListener errorListener() {
        /* ANTLR reports many kinds of errors, but we're only interested in
           syntax errors, so lets steal those from BaseErrorListener.  */
        return new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer,
                                    Object offendingSymbol, int line,
                                    int charPositionInLine, String msg,
                                    RecognitionException e) {
                var pos = new Position(line, charPositionInLine);
                error(new Location(pos, pos), "%s", msg);
            }
        };
    }

    public void error(Location location, String message, Object... args) {
        /* Could be improved to handle end also, later.  */
        var p = location.start();
        System.err.printf ("error: %d:%d: %s\n", p.line(), p.column(),
                message.formatted(args));
        setHadError(true);
    }

    private final VarType varType = new VarType();
    private final IntType intType = new IntType();
    private final FloatType floatType = new FloatType();
    private final DoubleType doubleType = new DoubleType();
    private final BoolType boolType = new BoolType();
    private final StringType stringType = new StringType();
    private final VoidType voidType = new VoidType();
    @Getter(AccessLevel.NONE)
    private final Map<Type, ArrayType> listTypes = new HashMap<>();

    public Type listOfType(Type elementType) {
        return listTypes.computeIfAbsent(elementType, ArrayType::new);
    }

    @Getter(AccessLevel.NONE)
    private final List<Function> functions = new ArrayList<>();

    public int addFunction(Function function) {
        var funcIndex = functions.size();
        functions.add(function);
        return funcIndex;
    }

    public Function getFunction(int functionIndex) {
        return functions.get(functionIndex);
    }

    @Getter(AccessLevel.NONE)
    private final IdentityHashMap<Declaration, Integer> globalIndices = new IdentityHashMap<>();

    public int declareGlobal(Declaration newGlobal) {
        var newGlobalNumber = globalIndices.size();
        var oldIndex = globalIndices.put(newGlobal, newGlobalNumber);
        /* Should not have been present.  */
        assert oldIndex == null;
        return newGlobalNumber;
    }

    public int getGlobalCount() {
        return globalIndices.size();
    }

    public Optional<Integer> getGlobalSlot(Declaration global) {
        var globalSlot = globalIndices.get(global);
        return Optional.ofNullable(globalSlot);
    }

    @Getter(AccessLevel.NONE)
    private int printedFunctionCount = 0;

    @Getter
    private int printedVariableCount = 0;

    private void printBlob(PrintStream out, Blob blob) {
        if (!blob.code().isEmpty())
            out.printf("%s- Code:\n", "  ");
        for (int i = 0; i < blob.code().size(); i++){
            var insn = blob.code().get(i);
            out.printf("%s  %4x: %s\n", "  ", i, insn);
        }
        if (!blob.constantTable().isEmpty())
            out.printf("%s- Constants:\n", "  ");
        for (int i = 0; i < blob.constantTable().size(); i++){
            out.printf("%s  %4x: %s\n", "  ", i, blob.constantTable().get(i));
        }
    }

    public void printNewAssembly(PrintStream out, Blob bytecode) {
        if (printedVariableCount < globalIndices.size()) {
            out.println("New globals: ");
        }

        globalIndices
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() >= printedVariableCount)
                .forEach(entry -> out.printf("  %4x: %s\n", entry.getValue(), entry.getKey().getName()));
        printedVariableCount = globalIndices.size();

        if (printedVariableCount < functions.size()) {
            out.println("New functions:");
        }

        for (; printedFunctionCount < functions.size(); printedFunctionCount++) {
            var function = getFunction(printedFunctionCount);
            var functionTag = "FUNCTION%x".formatted(printedFunctionCount);
            out.printf("  %-6s: Function '%s'\n'", functionTag, function.getFunctionDecl().getName());
            printBlob(out, function.getCode());

            out.println("  - UpValues: \n");
            var upValues = function.getUpValueMap();
            for (int u = 0; u < upValues.length; u++) {
                out.printf("    %4x: %4s\n", u, upValues[u].format());
            }
        }

        out.println("Toplevel blob:");
        printBlob(out, bytecode);
    }
}