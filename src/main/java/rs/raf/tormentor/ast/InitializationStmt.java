package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class InitializationStmt extends Statement {
    private Declaration name;
    private Expr value;

    public InitializationStmt(Location location, Declaration name, Expr value) {
        super(location);
        this.name = name;
        this.value = value;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Initialization of %s".formatted(name.getName()),
                () -> {
                    value.prettyPrint(pp);
                });
    }
}