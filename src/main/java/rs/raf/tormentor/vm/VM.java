package rs.raf.tormentor.vm;

import rs.raf.tormentor.Tormentor;

import java.util.ArrayList;

public class VM {
    private final Tormentor tormentor;

    public VM(Tormentor tormentor) {
        this.tormentor = tormentor;
    }

    private final ArrayList<Value> globals = new ArrayList<>();

    public static boolean canConvertToInt(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean canConvertToBool(String str) {
        return "true".equalsIgnoreCase(str) || "false".equalsIgnoreCase(str);
    }

    public void run(Blob blob) {
        var ip = 0;
        var callStack = new ArrayList<BlobInvocation>();

        while (globals.size() < tormentor.getGlobalCount()) {
            globals.add(null);
        }

        callStack.add(new BlobInvocation(blob));

        while (true) {
            var frame = callStack.getLast();
            var stack = frame.getOperandStack();
            var code = frame.getBlob().code();
            var constants = frame.getBlob().constantTable();
            var upValues = frame.getUpvalues();
            var locals = frame.getLocals();

            var instruction = code.get(ip++);
            var op = instruction.getOpCode();

            switch (op) {
                    case ADD, SUBTRACT, MULTIPLY, DIVIDE, RAISE -> {
                        var rhs = stack.getLast();
                        stack.removeLast();

                        var lhs = stack.getLast();
                        stack.removeLast();

                        if (lhs instanceof Value.Number && rhs instanceof Value.Number) {
                            var result = switch (op) {
                                case ADD -> ((Value.Number) lhs).number() + ((Value.Number) rhs).number();
                                case SUBTRACT -> ((Value.Number) lhs).number() - ((Value.Number) rhs).number();
                                case MULTIPLY -> ((Value.Number) lhs).number() * ((Value.Number) rhs).number();
                                case DIVIDE -> ((Value.Number) lhs).number() / ((Value.Number) rhs).number();
                                case RAISE -> Math.pow(((Value.Number) lhs).number(), ((Value.Number) rhs).number());
                                default -> throw new IllegalStateException("Unexpected value: " + op.name());
                            };
                            stack.add(new Value.Number(result));
                        } else if (lhs instanceof Value.String && rhs instanceof Value.String) {
                            if (op == Instruction.Code.ADD) {
                                stack.add(new Value.String(((Value.String) lhs).value() + ((Value.String) rhs).value()));
                            } else {
                                throw new IllegalStateException("Unsupported operation for strings: " + op.name());
                            }
                        } else {
                            throw new IllegalStateException("Unsupported types for operation: " + op.name());
                        }
                    }

                    case OR, AND, EQUAL_TO, NOT_EQUAL_TO -> {
                        var rhs = stack.getLast();
                        stack.removeLast();

                        var lhs = stack.getLast();
                        stack.removeLast();

                        if (lhs instanceof Value.Boolean && rhs instanceof Value.Boolean) {
                            var result = switch (op) {
                                case AND -> ((Value.Boolean) lhs).value() && ((Value.Boolean) rhs).value();
                                case OR -> ((Value.Boolean) lhs).value() || ((Value.Boolean) rhs).value();
                                case EQUAL_TO -> ((Value.Boolean) lhs).value() == ((Value.Boolean) rhs).value();
                                case NOT_EQUAL_TO -> ((Value.Boolean) lhs).value() != ((Value.Boolean) rhs).value();
                                default -> throw new IllegalStateException("Unexpected value: " + op.name());
                            };
                            stack.add(new Value.Boolean(result));
                        } else if (lhs instanceof Value.Number && rhs instanceof Value.Number) {
                            var result = switch (op) {
                                case EQUAL_TO -> ((Value.Number) lhs).number() == ((Value.Number) rhs).number();
                                case NOT_EQUAL_TO -> ((Value.Number) lhs).number() != ((Value.Number) rhs).number();
                                case AND, OR -> throw new IllegalStateException("AND/OR not supported for numbers");
                                default -> throw new IllegalStateException("Unexpected value: " + op.name());
                            };
                            stack.add(new Value.Boolean(result));
                        } else if (lhs instanceof Value.String && rhs instanceof Value.String) {
                            var result = switch (op) {
                                case EQUAL_TO -> ((Value.String) lhs).value().equals(((Value.String) rhs).value());
                                case NOT_EQUAL_TO -> !((Value.String) lhs).value().equals(((Value.String) rhs).value());
                                case AND, OR -> throw new IllegalStateException("AND/OR not supported for strings");
                                default -> throw new IllegalStateException("Unexpected value: " + op.name());
                            };
                            stack.add(new Value.Boolean(result));
                        } else {
                            throw new IllegalStateException("Unsupported types for logical operation: " + op.name());
                        }
                    }

                    case LESS, LESS_EQUAL, GREATER, GREATER_EQUAL -> {
                        var rhs = stack.getLast();
                        stack.removeLast();

                        var lhs = stack.getLast();
                        stack.removeLast();

                        if (lhs instanceof Value.Number && rhs instanceof Value.Number) {
                            var result = switch (op) {
                                case LESS -> ((Value.Number) lhs).number() < ((Value.Number) rhs).number();
                                case LESS_EQUAL -> ((Value.Number) lhs).number() <= ((Value.Number) rhs).number();
                                case GREATER -> ((Value.Number) lhs).number() > ((Value.Number) rhs).number();
                                case GREATER_EQUAL -> ((Value.Number) lhs).number() >= ((Value.Number) rhs).number();
                                default -> throw new IllegalStateException("Unexpected value: " + op.name());
                            };
                            stack.add(new Value.Boolean(result));
                        } else if (lhs instanceof Value.String && rhs instanceof Value.String) {
                            var result = switch (op) {
                                case LESS -> ((Value.String) lhs).value().compareTo(((Value.String) rhs).value()) < 0;
                                case LESS_EQUAL -> ((Value.String) lhs).value().compareTo(((Value.String) rhs).value()) <= 0;
                                case GREATER -> ((Value.String) lhs).value().compareTo(((Value.String) rhs).value()) > 0;
                                case GREATER_EQUAL -> ((Value.String) lhs).value().compareTo(((Value.String) rhs).value()) >= 0;
                                default -> throw new IllegalStateException("Unexpected value: " + op.name());
                            };
                            stack.add(new Value.Boolean(result));
                        } else {
                            throw new IllegalStateException("Unsupported types for comparison: " + op.name());
                        }
                    }

                case GET_GLOBAL -> {
                    stack.add(globals.get(instruction.getArg1()));
                }
                case GET_LOCAL -> {
                    stack.add(locals[instruction.getArg1()]);
                }
                case GET_UPVALUE -> {
                    stack.add(upValues[instruction.getArg1()]);
                }
                case SET_GLOBAL -> {
                    globals.set(instruction.getArg1(), stack.getLast());
                    stack.removeLast();
                }
                case SET_LOCAL -> {
                    locals[instruction.getArg1()] = stack.getLast();
                    stack.removeLast();
                }
                case ALLOCATE_ARRAY -> {
                    var cnt = instruction.getArg1();
                    int index = 0;
                    if (stack.size() >= cnt) {
                        var elements = new ArrayList<>(stack.subList(stack.size() - cnt, stack.size()));
                        for (int i = 0; i < cnt; i++)
                            stack.removeLast();
                        stack.add(new Value.Array(elements));
                    } else {
                        while (index < cnt) {
                            stack.add(new Value.Array(new ArrayList<>()));
                            index++;
                        }
                    }
                }


                case ARRAY_ACCESS -> {
                    var rhs = ((Value.Array) stack.getLast()).elements();
                    stack.removeLast();
                    var lhs = ((Value.Number) stack.getLast()).number();
                    stack.removeLast();
                    stack.add(rhs.get((int) lhs));
                }

                case SET_ARRAY_ELEMENT -> {
                    var value = stack.removeLast();
                    var index = (int) ((Value.Number) stack.removeLast()).number();
                    var array = (Value.Array) stack.removeLast();
                    array.setElement(index, value);
                }


                case PUSH_CONSTANT -> {
                    Object type = constants.get(instruction.getArg1());
                    if (type instanceof String) {
                        boolean convertToInt = canConvertToInt(type.toString());
                        boolean convertToBool = canConvertToBool(type.toString());
                        if (convertToInt) {
                            int value = Integer.parseInt(type.toString());
                            stack.add(new Value.Number(value));
                        }
                        else if (convertToBool) {
                            boolean value = Boolean.parseBoolean(type.toString());
                            stack.add(new Value.Boolean(value));
                        }
                    }
                    else if (type instanceof Integer) {
                        int value = Integer.parseInt(type.toString());
                        stack.add(new Value.Number(value));
                    }
                    else if (type instanceof Double) {
                        var value = Double.parseDouble(type.toString());
                        stack.add(new Value.Number(value));
                    }
                    else if (type instanceof Float) {
                        var value = Float.parseFloat(type.toString());
                        stack.add(new Value.Number(value));
                    }
                    else {
                        String value = String.valueOf(type);
                        stack.add(new Value.String(value));
                    }
                }

                case POP -> stack.removeLast();

                case FINISH_OUTER -> {
                    assert callStack.size() == 1;
                    assert ip == code.size();
                    return;
                }
                case PRINT -> {
                    var val = stack.getLast();
                    stack.removeLast();
                    val.print(System.out);
                    System.out.println();
                }

                case RETURN, RETURN_VOID -> {
                    final var retVoid = op == Instruction.Code.RETURN_VOID;
                    final var returnValue = retVoid ? null : stack.getLast();
                    ip = callStack.getLast().getPrevIp();
                    callStack.removeLast();
                    callStack.getLast().getOperandStack().add(returnValue);
                }

                case FUNCTION_CALL -> {
                    final var aty = instruction.getArg1();
                    final var operands = stack.subList(stack.size() - aty - 1,
                            stack.size());
                    final var closure = ((Value.Closure) operands.getFirst());

                    final var newLocals = new Value[closure.localCount()];
                    for (int i = 1; i < operands.size(); i++)
                        newLocals[i - 1] = operands.get(i);

                    final var invoc =
                            new BlobInvocation(closure.code(),
                                    closure.upvalues(),
                                    newLocals,
                                    ip);
                    callStack.add(invoc);
                    ip = 0;
                    for (int i = 0; i < aty + 1; i++)
                        stack.removeLast();
                }

                case JUMP -> {
                    ip = instruction.getArg1();
                }

                case JUMP_IF_FALSE -> {
                    var condition = stack.getLast();
                    stack.removeLast();

                    if (condition instanceof Value.Boolean(boolean value) && !value) {
                        ip = instruction.getArg1();
                    }
                }

                case BUILD_CLOSURE -> {
                    var fn = tormentor.getFunction(instruction.getArg1());
                    var um = fn.getUpValueMap();
                    var newUpvalues = new Value[um.length];
                    for (int u = 0; u < newUpvalues.length; u++)
                        newUpvalues[u] =
                                (switch (um[u].location()) {
                                    case UPVALUE -> upValues;
                                    case LOCAL -> locals;
                                })[um[u].slot()];
                    stack.add(new Value.Closure(fn.getCode(),
                            newUpvalues,
                            fn.getLocalCount()));
                }
            }
        }
    }
}