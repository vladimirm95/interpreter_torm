package rs.raf.tormentor.ast;

public final class ErrorExpr extends Expr {
    ErrorExpr(Location location) {
        super(location);
    }

    @Override
    public void prettyPrint(ASTPrettyPrinter pp) {
        pp.node("error", () -> {});
    }
}
