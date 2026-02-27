package rs.raf.tormentor.ast;

import lombok.*;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class ExprStmt extends Statement {
    private Expr expr;

    public ExprStmt(Location location, Expr expr) {
        super(location);
        this.expr = expr;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("EXPR_STMT", () -> expr.prettyPrint(pp));
    }
}