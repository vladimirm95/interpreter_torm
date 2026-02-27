package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class IncrementExpr extends Expr {
    private Declaration varName;
    private Type declaredType;

    public IncrementExpr(Location location, Declaration varName) {
        super(location);
        this.varName = varName;
        setOperation(Operation.INCREMENT);
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Increment", () -> {
            pp.terminal("Variable name: " + varName);
            pp.terminal("Type: " + declaredType.userReadableName());
        });
    }
}
