package rs.raf.tormentor.ast;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class BoolVal extends Expr {
    private String value;

    public BoolVal(Location location, String value) {
        super(location);
        this.value = value;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Bool value", () -> pp.terminal(Objects.toString(value)));
    }
}
