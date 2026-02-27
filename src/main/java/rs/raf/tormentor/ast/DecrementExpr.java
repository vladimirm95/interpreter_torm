package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class DecrementExpr extends Expr {
    private Declaration varName;
    private Type declaredType;

    public DecrementExpr(Location location, Declaration varName) {
        super(location);
        this.varName = varName;
        setOperation(Operation.DECREMENT);
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Decrement", () -> {
            pp.terminal("Variable name: " + varName);
            pp.terminal("Type: " + declaredType.userReadableName());
        });
    }
}