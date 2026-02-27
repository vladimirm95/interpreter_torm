package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class FunctionDecl extends Declaration{
    private Arguments args;
    private Type returnType;
    private String name;
    private StatementList body;

    public FunctionDecl (Location location, Arguments args, String name, StatementList body, Type returnType) {
        super (location, name, null);
        this.args = args;
        this.name = name;
        this.body = body;
        this.returnType = returnType;
        setDeclaredType(returnType);
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Function Declaration", () -> {
            pp.terminal("Function name: " + name);
            pp.node("Return Type", () -> {
                if (returnType != null) {
                    pp.terminal("Type: " + returnType.userReadableName());
                } else {
                    pp.terminal("Void");
                }
            });
            pp.node("Arguments", () -> args.prettyPrint(pp));
            pp.node("Body", () -> body.prettyPrint(pp));
        });
    }
}
