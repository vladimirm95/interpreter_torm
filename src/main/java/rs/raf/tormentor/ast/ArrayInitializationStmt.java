package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class ArrayInitializationStmt extends Statement{
    private Declaration varName;
    private String index;
    private List<Expr> values;
    private Type declaredType;

    public ArrayInitializationStmt(Location location, Declaration varName, String index, List<Expr> values) {
        super(location);
        this.varName = varName;
        this.index = index;
        this.values = values;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        if (values.size() == 1) {
            pp.node("Initialization of array \"%s\" at index %s of type %s".formatted(varName.getName(), index, declaredType.userReadableName()), () -> {
                for (Expr expr : values) {
                    expr.prettyPrint(pp);
                }
            });
        }
        else {
            pp.node("Initialization of array \"%s\" of type %s".formatted(varName.getName(), declaredType.userReadableName()), () -> {
                for (Expr expr : values) {
                    expr.prettyPrint(pp);
                }
            });
        }
    }
}
