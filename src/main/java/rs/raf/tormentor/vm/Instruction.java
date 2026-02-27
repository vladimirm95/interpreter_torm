package rs.raf.tormentor.vm;

import lombok.Data;

@Data
public final class Instruction {
    public enum Code {
        ADD,
        SUBTRACT,
        MULTIPLY,
        DIVIDE,
        RAISE,

        OR,
        AND,
        NOT,
        EQUAL_TO,
        NOT_EQUAL_TO,
        GREATER,
        GREATER_EQUAL,
        LESS,
        LESS_EQUAL,

        ALLOCATE_ARRAY(1),
        ARRAY_ACCESS(1),
        SET_ARRAY_ELEMENT,

        FUNCTION_CALL(1),

        RETURN,
        RETURN_VOID,

        BUILD_CLOSURE(1),

        PUSH_CONSTANT(1),
        POP,

        SET_LOCAL(1),
        GET_LOCAL(1),
        SET_GLOBAL(1),
        GET_GLOBAL(1),

        GET_UPVALUE(1),

        PRINT,
        READ(1),

        JUMP(1),
        JUMP_IF_FALSE(1),

        FINISH_OUTER
        ;
        public final int argCount;

        Code() {
            this(0);
        }

        Code(int argCount) {
            this.argCount = argCount;
        }
    }

    private final Code opCode;
    private int arg1 = -1;

    public Instruction(Code opCode) {
        assert opCode.argCount == 0;
        this.opCode = opCode;
    }

    public Instruction(Code opCode, int arg1) {
        assert opCode.argCount == 1;
        this.opCode = opCode;
        this.arg1 = arg1;
    }

    public void setArg1(int arg1) {
        assert opCode.argCount >= 2;
        this.arg1 = arg1;
    }

    @Override
    public String toString() {
        var sb = new StringBuilder();
        sb.append(opCode);
        if (opCode.argCount >= 1) {
            sb.append(" ").append(arg1);
        }
        return sb.toString();
    }
}
