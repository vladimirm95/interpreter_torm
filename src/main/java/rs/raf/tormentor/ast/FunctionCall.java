package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class FunctionCall extends Expr {
    private String functionName;
    private Expr function;
    private List<Expr> args;

    public FunctionCall(Location location, Expr function, String functionName, List<Expr> args) {
        super(location);
        this.function = function;
        this.args = args;
        this.functionName = functionName;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Function call", () -> {
            pp.node("Function name:", () -> function.prettyPrint(pp));
            pp.node("Arguments", () -> {
                for(Expr arg : args) {
                    arg.prettyPrint(pp);
                }
            });
        });
    }
}
