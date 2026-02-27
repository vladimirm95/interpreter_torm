package rs.raf.tormentor.ast;

import java.util.List;

import lombok.*;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class StatementList extends Statement {
    private List<Statement> stmts;

    public StatementList(Location location, List<Statement> stmts) {
        super(location);
        this.stmts = stmts;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Statements", () -> stmts.forEach (x -> x.prettyPrint(pp)));
    }
}
