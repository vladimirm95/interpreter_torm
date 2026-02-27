// Generated from C:/Users/Vlade/Desktop/Tormentor/src/main/antlr4/tormentor/parser/Tormentor.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link TormentorParser}.
 */
public interface TormentorListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link TormentorParser#start}.
	 * @param ctx the parse tree
	 */
	void enterStart(TormentorParser.StartContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#start}.
	 * @param ctx the parse tree
	 */
	void exitStart(TormentorParser.StartContext ctx);
	/**
	 * Enter a parse tree produced by {@link TormentorParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(TormentorParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(TormentorParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TormentorParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(TormentorParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(TormentorParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link TormentorParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void enterPrintStatement(TormentorParser.PrintStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#printStatement}.
	 * @param ctx the parse tree
	 */
	void exitPrintStatement(TormentorParser.PrintStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link TormentorParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(TormentorParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(TormentorParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TormentorParser#additionExpr}.
	 * @param ctx the parse tree
	 */
	void enterAdditionExpr(TormentorParser.AdditionExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#additionExpr}.
	 * @param ctx the parse tree
	 */
	void exitAdditionExpr(TormentorParser.AdditionExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TormentorParser#multiplicationExpr}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicationExpr(TormentorParser.MultiplicationExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#multiplicationExpr}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicationExpr(TormentorParser.MultiplicationExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link TormentorParser#exponentExpr}.
	 * @param ctx the parse tree
	 */
	void enterExponentExpr(TormentorParser.ExponentExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#exponentExpr}.
	 * @param ctx the parse tree
	 */
	void exitExponentExpr(TormentorParser.ExponentExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NumberConstant}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterNumberConstant(TormentorParser.NumberConstantContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NumberConstant}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitNumberConstant(TormentorParser.NumberConstantContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableReference}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterVariableReference(TormentorParser.VariableReferenceContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableReference}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitVariableReference(TormentorParser.VariableReferenceContext ctx);
	/**
	 * Enter a parse tree produced by the {@code GroupingOperator}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterGroupingOperator(TormentorParser.GroupingOperatorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code GroupingOperator}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitGroupingOperator(TormentorParser.GroupingOperatorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VectorConstructor}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterVectorConstructor(TormentorParser.VectorConstructorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VectorConstructor}
	 * labeled alternative in {@link TormentorParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitVectorConstructor(TormentorParser.VectorConstructorContext ctx);
	/**
	 * Enter a parse tree produced by {@link TormentorParser#vectorLiteral}.
	 * @param ctx the parse tree
	 */
	void enterVectorLiteral(TormentorParser.VectorLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link TormentorParser#vectorLiteral}.
	 * @param ctx the parse tree
	 */
	void exitVectorLiteral(TormentorParser.VectorLiteralContext ctx);
}