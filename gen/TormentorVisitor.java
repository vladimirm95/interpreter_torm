// Generated from C:/Users/Vlade/Desktop/Tormentor/src/main/antlr4/tormentor/parser/Tormentor.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link TormentorParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface TormentorVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link TormentorParser#start}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStart(TormentorParser.StartContext ctx);
	/**
	 * Visit a parse tree produced by {@link TormentorParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(TormentorParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TormentorParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(TormentorParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link TormentorParser#printStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStatement(TormentorParser.PrintStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link TormentorParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(TormentorParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link TormentorParser#additionExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditionExpr(TormentorParser.AdditionExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link TormentorParser#multiplicationExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicationExpr(TormentorParser.MultiplicationExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link TormentorParser#exponentExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExponentExpr(TormentorParser.ExponentExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NumberConstant}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNumberConstant(TormentorParser.NumberConstantContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableReference}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableReference(TormentorParser.VariableReferenceContext ctx);
	/**
	 * Visit a parse tree produced by the {@code GroupingOperator}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGroupingOperator(TormentorParser.GroupingOperatorContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VectorConstructor}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorConstructor(TormentorParser.VectorConstructorContext ctx);
	/**
	 * Visit a parse tree produced by {@link TormentorParser#vectorLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVectorLiteral(TormentorParser.VectorLiteralContext ctx);
}