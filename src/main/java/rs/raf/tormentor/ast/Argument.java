package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class Argument extends Statement {
    private Type type;
    private final String identifier;
    private Declaration declaration;

    public Argument(Location loc, String identifier, Type type) {
        super(loc);
        this.identifier = identifier;
        this.type = type;
    }

    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Argument", () -> {
            if (type != null) {
                pp.terminal("type: " + type.userReadableName());
            }
            pp.terminal("identifier: " + identifier);
            pp.terminal("Identity: %s"
                    .formatted(Objects.toIdentityString(declaration)));
        });
    }
}
