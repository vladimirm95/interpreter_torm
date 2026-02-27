package rs.raf.tormentor.ast;

import lombok.*;

import java.util.Objects;

/** A variable declaration.  */
@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public sealed class Declaration extends Statement permits FunctionDecl, ArrayDeclarationStmt {
    private String name;
    private Expr value;

    /** Type of the value stored in this variable.  */
    private Type declaredType;

    public Declaration(Location location, String name, Expr value) {
        super(location);
        this.name = name;
        this.value = value;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Declaration of %s".formatted(name),
                () -> {
                    value.prettyPrint(pp);
                    pp.terminal("Type of: %s".formatted(declaredType.userReadableName()));
                    pp.terminal("Identity: %s"
                            .formatted(Objects.toIdentityString(this)));
                });
    }
}