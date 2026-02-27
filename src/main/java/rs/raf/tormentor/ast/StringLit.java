package rs.raf.tormentor.ast;

import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
public final class StringLit extends Expr {
    private String value;

    public StringLit(Location location, String value) {
        super(location);
        this.value = value;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("String value", () -> pp.terminal(Objects.toString(value)));
    }
}
