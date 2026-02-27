package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class UsingStmt extends Statement {
    private String library;

    public UsingStmt(Location location, String library) {
        super(location);
        this.library = library;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Using", () -> pp.terminal(library + " library"));
    }
}
