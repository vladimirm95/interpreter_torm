package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class DecrementStmt extends Statement {
    private String name;
    private Declaration deName;
    private String stringValue;
    private Expr value;
    private Type declaredType;
    private Type valueType;

    public DecrementStmt(Location location, Declaration name, Expr value) {
        super(location);
        this.deName = name;
        this.value = value;
    }

    public DecrementStmt(Location location, String name, String stringValue) {
        super(location);
        this.name = name;
        this.stringValue = stringValue;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        typeOfIncrement(pp, value, deName, name, declaredType, stringValue, valueType);
    }

    static void typeOfIncrement(ASTPrettyPrinter pp, Expr value, Declaration declarationName, String name, Type declaredType, String stringValue, Type valueType) {
        if(value != null) {
            pp.node("Decrement of %s by".formatted(declarationName.getName()), () -> {
                pp.terminal("Type: " + declaredType.userReadableName());
                value.prettyPrint(pp);
            });
        }
        else {
            pp.node("Decrement of %s by".formatted(name), () -> {
                pp.terminal("Value: " + stringValue);
                pp.terminal("Type: " + declaredType.userReadableName());
                pp.terminal("Value type of " + stringValue + ": " + valueType.userReadableName());
            });
        }
    }
}
