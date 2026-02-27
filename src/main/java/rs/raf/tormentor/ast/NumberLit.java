package rs.raf.tormentor.ast;

import java.util.Objects;

import lombok.*;

@Getter
@Setter
@EqualsAndHashCode(callSuper=true)
public final class NumberLit extends Expr {
    private double value;

    public NumberLit(Location location, double value) {
        super(location);
        this.value = value;
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("Number", () -> pp.terminal(Objects.toString(value)));
    }

}