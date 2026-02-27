package rs.raf.tormentor.ast;

import lombok.*;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class PrintStmt extends Statement {
    private List<Expr> args;

    public PrintStmt(Location location, List<Expr> args) {
        super(location);
        this.args = args;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Printing",
                () -> args.forEach(x -> x.prettyPrint(pp)));
    }
}