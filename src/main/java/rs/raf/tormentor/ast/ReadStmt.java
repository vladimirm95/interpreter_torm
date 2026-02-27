package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class ReadStmt extends Statement {
    private List<Type> args;
    private List<Declaration> vars;

    public ReadStmt(Location location, List<Type> args, List<Declaration> vars) {
        super(location);
        this.args = args;
        this.vars = vars;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        List<String> types = new ArrayList<>();

        for (int i = 0; i < args.size(); i++) {
            types.add(args.get(i).userReadableName());
            if (i < args.size() - 1) {
                types.add(", ");
            }
        }

        StringBuilder sb = new StringBuilder();
        for (String type : types) {
            sb.append(type);
        }

        pp.node("Reading variables %s".formatted(sb.toString()), () -> {
            for (Declaration var : vars) {
                var.prettyPrint(pp);
            }
        });
    }
}
