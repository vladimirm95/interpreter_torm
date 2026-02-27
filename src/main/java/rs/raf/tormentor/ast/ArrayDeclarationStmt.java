package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class ArrayDeclarationStmt extends Declaration {
    private Declaration varName;
    private Expr size;
    private int arraySize;
    private List<Expr> values;
    private Type declaredType;

    public ArrayDeclarationStmt(Location location, Type declaredType, Declaration varName, Expr size, List<Expr> values) {
        super(location, varName.getName(), null);
        this.declaredType = declaredType;
        this.varName = varName;
        this.size = size;
        this.values = values;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Declaration of array \"%s\" of type %s".formatted(varName.getName(), declaredType.userReadableName()), () -> {
            pp.node("Size", () -> {
                size.prettyPrint(pp);
            });
            pp.node("Values", () -> {
                values.forEach(expr -> expr.prettyPrint(pp));
            });
        });
    }
}
