package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class ArrayAccessExpr extends Expr {
    private Declaration varName;
    private Expr index;
    private int arrayIndex;
    private Type declaredType;

    public ArrayAccessExpr(Location location, Declaration varName, Expr index) {
        super(location);
        this.varName = varName;
        this.index = index;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Access to array \"%s\" at index".formatted(varName.getName()), () -> index.prettyPrint(pp));
    }
}
