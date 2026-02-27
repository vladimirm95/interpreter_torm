package rs.raf.tormentor.ast;

import java.util.Objects;

import lombok.*;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public sealed class Expr extends Tree
        permits ArrayAccessExpr, BoolVal, DecrementExpr, ErrorExpr, FunctionCall, IncrementExpr, NumberLit, StringLit, VarRef, VectorExpr {

    public enum Operation {
        ADD("+"),
        ADDMULTIPLE("+="),
        SUB("-"),
        SUBMULTIPLE("-="),
        MUL("*"),
        MULMULTIPLE("*="),
        DIV("/"),
        DIVMULTIPLE("/="),
        INCREMENT("++"),
        DECREMENT("--"),
        POW("^"),
        GREATER(">"),
        LESS("<"),
        GREATER_EQUAL(">="),
        LESS_EQUAL("<="),
        EQUAL_TO("=="),
        NOT_EQUAL_TO("!="),
        NOT("not"),
        LOGICAL_NOT("!"),
        AND("and"),
        LOGICAL_AND("&&"),
        OR("or"),
        LOGICAL_OR("||"),
        /** A vector or a number or a variable.  */
        VALUE(null);

        public final String label;

        Operation(String label) {
            this.label = label;
        }
    }

    private Operation operation;
    private Expr lhs;
    private Expr rhs;
    private Type resultType;

    public Expr(Location location, Operation operation, Expr lhs, Expr rhs) {
        super(location);
        if (operation == Operation.VALUE)
            throw new IllegalArgumentException("cannot construct a value like that");
        this.operation = operation;
        this.lhs = Objects.requireNonNull(lhs);
        this.rhs = Objects.requireNonNull(rhs);
    }

    public Expr(Location location, Operation operation, Expr operand) {
        super(location);
        if (operation != Operation.NOT && operation != Operation.LOGICAL_NOT)
            throw new IllegalArgumentException("Unary constructor is only for NOT operations");
        this.operation = operation;
        this.lhs = Objects.requireNonNull(operand);
        this.rhs = null;
    }

    protected Expr(Location location) {
        super(location);
        this.operation = Operation.VALUE;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        if (rhs != null) {
            pp.node(operation.label, () -> {
                lhs.prettyPrint(pp);
                rhs.prettyPrint(pp);
            });
        } else {
            pp.node(operation.label, () -> lhs.prettyPrint(pp));
        }
    }
}
