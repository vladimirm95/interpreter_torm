package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class ForStmt extends Statement {
    private Declaration declaration;
    private Expr expr1;
    private Expr expr2;
    private Statement statement;
    private List<Statement> body;

    public ForStmt(Location location, Declaration declaration, Expr expr1, Expr expr2, Statement statement, List<Statement> body) {
        super(location);
        this.declaration = declaration;
        this.expr1 = expr1;
        this.expr2 = expr2;
        this.statement = statement;
        this.body = body;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        if (expr2 instanceof IncrementExpr) {
            pp.node("For increment statement", () -> {
                declaration.prettyPrint(pp);
                expr1.prettyPrint(pp);
                expr2.prettyPrint(pp);
                pp.node("Body", () -> body.forEach(b -> b.prettyPrint(pp)));
            });
        }
        if (expr2 instanceof DecrementExpr) {
            pp.node("For decrement statement", () -> {
                declaration.prettyPrint(pp);
                expr1.prettyPrint(pp);
                expr2.prettyPrint(pp);
                pp.node("Body", () -> body.forEach(b -> b.prettyPrint(pp)));
            });
        }
        if (statement instanceof IncrementStmt) {
            pp.node("For increment statement", () -> {
                declaration.prettyPrint(pp);
                expr1.prettyPrint(pp);
                statement.prettyPrint(pp);
                pp.node("Body", () -> body.forEach(b -> b.prettyPrint(pp)));
            });
        }
        if (statement instanceof DecrementStmt) {
            pp.node("For decrement statement", () -> {
                declaration.prettyPrint(pp);
                expr1.prettyPrint(pp);
                statement.prettyPrint(pp);
                pp.node("Body", () -> body.forEach(b -> b.prettyPrint(pp)));
            });
        }
    }
}
