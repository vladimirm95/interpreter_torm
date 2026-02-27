package rs.raf.tormentor.ast;

public sealed abstract class Statement extends Tree
        permits Argument, Arguments, ArrayInitializationStmt,
        Declaration, DecrementStmt, ExprStmt, ForStmt, IfStmt, UsingStmt, IncrementStmt,
        InitializationStmt, PrintStmt, ReadStmt, ReturnStmt, StatementList, WhileStmt {
    public Statement(Location location) {
        super(location);
    }
}
