package rs.raf.tormentor.ast;

import lombok.*;

import java.util.Objects;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class VarRef extends Expr {
    private Declaration variable;

    VarRef(Location location, Declaration variable) {
        super(location);
        this.variable = variable;
        setResultType(variable.getDeclaredType());
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node(variable.getDeclaredType().userReadableName(), () -> {
            pp.terminal(variable.getName());
            pp.terminal("Identity: %s"
                    .formatted(Objects.toIdentityString(variable)));
        });
    }
}
