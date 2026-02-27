package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class WhileStmt extends Statement {
    private Expr condition;
    private List<Statement> body;

    public WhileStmt(Location location, Expr condition, List<Statement> body) {
        super(location);
        this.condition = condition;
        this.body = body;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("While statement",
                () -> {
                    pp.node("Condition", () -> condition.prettyPrint(pp));
                    pp.node("Body", () -> body.forEach(stmt -> stmt.prettyPrint(pp)));
                });
    }
}
