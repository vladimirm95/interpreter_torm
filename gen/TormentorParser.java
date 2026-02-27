// Generated from C:/Users/Vlade/Desktop/Tormentor/src/main/antlr4/tormentor/parser/Tormentor.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class TormentorParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, LEFT_PAREN=3, RIGHT_PAREN=4, CARET=5, STAR=6, SLASH=7, 
		PLUS=8, MINUS=9, VECTOR_OPEN=10, VECTOR_CLOSE=11, COMMA=12, EQUAL=13, 
		PRINT=14, NUMBER=15, IDENTIFIER=16, SPACES=17, COMMENT=18, LINE_COMMENT=19;
	public static final int
		RULE_start = 0, RULE_statement = 1, RULE_declaration = 2, RULE_printStatement = 3, 
		RULE_expr = 4, RULE_additionExpr = 5, RULE_multiplicationExpr = 6, RULE_exponentExpr = 7, 
		RULE_atom = 8, RULE_vectorLiteral = 9;
	private static String[] makeRuleNames() {
		return new String[] {
			"start", "statement", "declaration", "printStatement", "expr", "additionExpr", 
			"multiplicationExpr", "exponentExpr", "atom", "vectorLiteral"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "';'", "'let'", "'('", "')'", "'^'", "'*'", "'/'", "'+'", "'-'", 
			"'<'", "'>'", "','", "'='", "'print'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, "LEFT_PAREN", "RIGHT_PAREN", "CARET", "STAR", "SLASH", 
			"PLUS", "MINUS", "VECTOR_OPEN", "VECTOR_CLOSE", "COMMA", "EQUAL", "PRINT", 
			"NUMBER", "IDENTIFIER", "SPACES", "COMMENT", "LINE_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Tormentor.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public TormentorParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StartContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(TormentorParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public StartContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_start; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterStart(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitStart(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitStart(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StartContext start() throws RecognitionException {
		StartContext _localctx = new StartContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_start);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(23);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 115724L) != 0)) {
				{
				{
				setState(20);
				statement();
				}
				}
				setState(25);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(26);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public DeclarationContext declaration() {
			return getRuleContext(DeclarationContext.class,0);
		}
		public PrintStatementContext printStatement() {
			return getRuleContext(PrintStatementContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(37);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__1:
				enterOuterAlt(_localctx, 1);
				{
				setState(28);
				declaration();
				setState(29);
				match(T__0);
				}
				break;
			case PRINT:
				enterOuterAlt(_localctx, 2);
				{
				setState(31);
				printStatement();
				setState(32);
				match(T__0);
				}
				break;
			case LEFT_PAREN:
			case VECTOR_OPEN:
			case NUMBER:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 3);
				{
				setState(34);
				expr();
				setState(35);
				match(T__0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(TormentorParser.IDENTIFIER, 0); }
		public TerminalNode EQUAL() { return getToken(TormentorParser.EQUAL, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public DeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclarationContext declaration() throws RecognitionException {
		DeclarationContext _localctx = new DeclarationContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_declaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(39);
			match(T__1);
			setState(40);
			match(IDENTIFIER);
			setState(41);
			match(EQUAL);
			setState(42);
			expr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrintStatementContext extends ParserRuleContext {
		public TerminalNode PRINT() { return getToken(TormentorParser.PRINT, 0); }
		public TerminalNode LEFT_PAREN() { return getToken(TormentorParser.LEFT_PAREN, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode RIGHT_PAREN() { return getToken(TormentorParser.RIGHT_PAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(TormentorParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TormentorParser.COMMA, i);
		}
		public PrintStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_printStatement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterPrintStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitPrintStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitPrintStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrintStatementContext printStatement() throws RecognitionException {
		PrintStatementContext _localctx = new PrintStatementContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_printStatement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(44);
			match(PRINT);
			setState(45);
			match(LEFT_PAREN);
			setState(46);
			expr();
			setState(51);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(47);
				match(COMMA);
				setState(48);
				expr();
				}
				}
				setState(53);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(54);
			match(RIGHT_PAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprContext extends ParserRuleContext {
		public AdditionExprContext additionExpr() {
			return getRuleContext(AdditionExprContext.class,0);
		}
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		ExprContext _localctx = new ExprContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_expr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(56);
			additionExpr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AdditionExprContext extends ParserRuleContext {
		public MultiplicationExprContext initial;
		public Token PLUS;
		public List<Token> op = new ArrayList<Token>();
		public Token MINUS;
		public Token _tset92;
		public MultiplicationExprContext multiplicationExpr;
		public List<MultiplicationExprContext> rest = new ArrayList<MultiplicationExprContext>();
		public List<MultiplicationExprContext> multiplicationExpr() {
			return getRuleContexts(MultiplicationExprContext.class);
		}
		public MultiplicationExprContext multiplicationExpr(int i) {
			return getRuleContext(MultiplicationExprContext.class,i);
		}
		public List<TerminalNode> PLUS() { return getTokens(TormentorParser.PLUS); }
		public TerminalNode PLUS(int i) {
			return getToken(TormentorParser.PLUS, i);
		}
		public List<TerminalNode> MINUS() { return getTokens(TormentorParser.MINUS); }
		public TerminalNode MINUS(int i) {
			return getToken(TormentorParser.MINUS, i);
		}
		public AdditionExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_additionExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterAdditionExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitAdditionExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitAdditionExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdditionExprContext additionExpr() throws RecognitionException {
		AdditionExprContext _localctx = new AdditionExprContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_additionExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			((AdditionExprContext)_localctx).initial = multiplicationExpr();
			setState(63);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PLUS || _la==MINUS) {
				{
				{
				setState(59);
				((AdditionExprContext)_localctx)._tset92 = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==PLUS || _la==MINUS) ) {
					((AdditionExprContext)_localctx)._tset92 = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				((AdditionExprContext)_localctx).op.add(((AdditionExprContext)_localctx)._tset92);
				setState(60);
				((AdditionExprContext)_localctx).multiplicationExpr = multiplicationExpr();
				((AdditionExprContext)_localctx).rest.add(((AdditionExprContext)_localctx).multiplicationExpr);
				}
				}
				setState(65);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MultiplicationExprContext extends ParserRuleContext {
		public ExponentExprContext initial;
		public Token STAR;
		public List<Token> op = new ArrayList<Token>();
		public Token SLASH;
		public Token _tset118;
		public ExponentExprContext exponentExpr;
		public List<ExponentExprContext> rest = new ArrayList<ExponentExprContext>();
		public List<ExponentExprContext> exponentExpr() {
			return getRuleContexts(ExponentExprContext.class);
		}
		public ExponentExprContext exponentExpr(int i) {
			return getRuleContext(ExponentExprContext.class,i);
		}
		public List<TerminalNode> STAR() { return getTokens(TormentorParser.STAR); }
		public TerminalNode STAR(int i) {
			return getToken(TormentorParser.STAR, i);
		}
		public List<TerminalNode> SLASH() { return getTokens(TormentorParser.SLASH); }
		public TerminalNode SLASH(int i) {
			return getToken(TormentorParser.SLASH, i);
		}
		public MultiplicationExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_multiplicationExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterMultiplicationExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitMultiplicationExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitMultiplicationExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MultiplicationExprContext multiplicationExpr() throws RecognitionException {
		MultiplicationExprContext _localctx = new MultiplicationExprContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_multiplicationExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(66);
			((MultiplicationExprContext)_localctx).initial = exponentExpr();
			setState(71);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==STAR || _la==SLASH) {
				{
				{
				setState(67);
				((MultiplicationExprContext)_localctx)._tset118 = _input.LT(1);
				_la = _input.LA(1);
				if ( !(_la==STAR || _la==SLASH) ) {
					((MultiplicationExprContext)_localctx)._tset118 = (Token)_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				((MultiplicationExprContext)_localctx).op.add(((MultiplicationExprContext)_localctx)._tset118);
				setState(68);
				((MultiplicationExprContext)_localctx).exponentExpr = exponentExpr();
				((MultiplicationExprContext)_localctx).rest.add(((MultiplicationExprContext)_localctx).exponentExpr);
				}
				}
				setState(73);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExponentExprContext extends ParserRuleContext {
		public AtomContext lhs;
		public ExponentExprContext rhs;
		public AtomContext atom() {
			return getRuleContext(AtomContext.class,0);
		}
		public TerminalNode CARET() { return getToken(TormentorParser.CARET, 0); }
		public ExponentExprContext exponentExpr() {
			return getRuleContext(ExponentExprContext.class,0);
		}
		public ExponentExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exponentExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterExponentExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitExponentExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitExponentExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExponentExprContext exponentExpr() throws RecognitionException {
		ExponentExprContext _localctx = new ExponentExprContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_exponentExpr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(74);
			((ExponentExprContext)_localctx).lhs = atom();
			setState(77);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==CARET) {
				{
				setState(75);
				match(CARET);
				setState(76);
				((ExponentExprContext)_localctx).rhs = exponentExpr();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AtomContext extends ParserRuleContext {
		public AtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atom; }
	 
		public AtomContext() { }
		public void copyFrom(AtomContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class GroupingOperatorContext extends AtomContext {
		public TerminalNode LEFT_PAREN() { return getToken(TormentorParser.LEFT_PAREN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RIGHT_PAREN() { return getToken(TormentorParser.RIGHT_PAREN, 0); }
		public GroupingOperatorContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterGroupingOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitGroupingOperator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitGroupingOperator(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableReferenceContext extends AtomContext {
		public TerminalNode IDENTIFIER() { return getToken(TormentorParser.IDENTIFIER, 0); }
		public VariableReferenceContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterVariableReference(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitVariableReference(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitVariableReference(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class NumberConstantContext extends AtomContext {
		public TerminalNode NUMBER() { return getToken(TormentorParser.NUMBER, 0); }
		public NumberConstantContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterNumberConstant(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitNumberConstant(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitNumberConstant(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VectorConstructorContext extends AtomContext {
		public VectorLiteralContext vectorLiteral() {
			return getRuleContext(VectorLiteralContext.class,0);
		}
		public VectorConstructorContext(AtomContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterVectorConstructor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitVectorConstructor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitVectorConstructor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AtomContext atom() throws RecognitionException {
		AtomContext _localctx = new AtomContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_atom);
		try {
			setState(86);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				_localctx = new NumberConstantContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(79);
				match(NUMBER);
				}
				break;
			case IDENTIFIER:
				_localctx = new VariableReferenceContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(80);
				match(IDENTIFIER);
				}
				break;
			case LEFT_PAREN:
				_localctx = new GroupingOperatorContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(81);
				match(LEFT_PAREN);
				setState(82);
				expr();
				setState(83);
				match(RIGHT_PAREN);
				}
				break;
			case VECTOR_OPEN:
				_localctx = new VectorConstructorContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(85);
				vectorLiteral();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VectorLiteralContext extends ParserRuleContext {
		public TerminalNode VECTOR_OPEN() { return getToken(TormentorParser.VECTOR_OPEN, 0); }
		public TerminalNode VECTOR_CLOSE() { return getToken(TormentorParser.VECTOR_CLOSE, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(TormentorParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(TormentorParser.COMMA, i);
		}
		public VectorLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_vectorLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).enterVectorLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof TormentorListener ) ((TormentorListener)listener).exitVectorLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof TormentorVisitor ) return ((TormentorVisitor<? extends T>)visitor).visitVectorLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VectorLiteralContext vectorLiteral() throws RecognitionException {
		VectorLiteralContext _localctx = new VectorLiteralContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_vectorLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(88);
			match(VECTOR_OPEN);
			setState(97);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 99336L) != 0)) {
				{
				setState(89);
				expr();
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(90);
					match(COMMA);
					setState(91);
					expr();
					}
					}
					setState(96);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(99);
			match(VECTOR_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0013f\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0001\u0000\u0005\u0000\u0016\b\u0000\n\u0000"+
		"\f\u0000\u0019\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0003\u0001&\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0005\u00032\b\u0003\n\u0003\f\u00035\t\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0005\u0005>\b\u0005\n\u0005\f\u0005A\t\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0005\u0006F\b\u0006\n\u0006\f\u0006I\t\u0006\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0003\u0007N\b\u0007\u0001\b\u0001\b\u0001\b"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0003\bW\b\b\u0001\t\u0001\t\u0001\t"+
		"\u0001\t\u0005\t]\b\t\n\t\f\t`\t\t\u0003\tb\b\t\u0001\t\u0001\t\u0001"+
		"\t\u0000\u0000\n\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0000"+
		"\u0002\u0001\u0000\b\t\u0001\u0000\u0006\u0007g\u0000\u0017\u0001\u0000"+
		"\u0000\u0000\u0002%\u0001\u0000\u0000\u0000\u0004\'\u0001\u0000\u0000"+
		"\u0000\u0006,\u0001\u0000\u0000\u0000\b8\u0001\u0000\u0000\u0000\n:\u0001"+
		"\u0000\u0000\u0000\fB\u0001\u0000\u0000\u0000\u000eJ\u0001\u0000\u0000"+
		"\u0000\u0010V\u0001\u0000\u0000\u0000\u0012X\u0001\u0000\u0000\u0000\u0014"+
		"\u0016\u0003\u0002\u0001\u0000\u0015\u0014\u0001\u0000\u0000\u0000\u0016"+
		"\u0019\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0017"+
		"\u0018\u0001\u0000\u0000\u0000\u0018\u001a\u0001\u0000\u0000\u0000\u0019"+
		"\u0017\u0001\u0000\u0000\u0000\u001a\u001b\u0005\u0000\u0000\u0001\u001b"+
		"\u0001\u0001\u0000\u0000\u0000\u001c\u001d\u0003\u0004\u0002\u0000\u001d"+
		"\u001e\u0005\u0001\u0000\u0000\u001e&\u0001\u0000\u0000\u0000\u001f \u0003"+
		"\u0006\u0003\u0000 !\u0005\u0001\u0000\u0000!&\u0001\u0000\u0000\u0000"+
		"\"#\u0003\b\u0004\u0000#$\u0005\u0001\u0000\u0000$&\u0001\u0000\u0000"+
		"\u0000%\u001c\u0001\u0000\u0000\u0000%\u001f\u0001\u0000\u0000\u0000%"+
		"\"\u0001\u0000\u0000\u0000&\u0003\u0001\u0000\u0000\u0000\'(\u0005\u0002"+
		"\u0000\u0000()\u0005\u0010\u0000\u0000)*\u0005\r\u0000\u0000*+\u0003\b"+
		"\u0004\u0000+\u0005\u0001\u0000\u0000\u0000,-\u0005\u000e\u0000\u0000"+
		"-.\u0005\u0003\u0000\u0000.3\u0003\b\u0004\u0000/0\u0005\f\u0000\u0000"+
		"02\u0003\b\u0004\u00001/\u0001\u0000\u0000\u000025\u0001\u0000\u0000\u0000"+
		"31\u0001\u0000\u0000\u000034\u0001\u0000\u0000\u000046\u0001\u0000\u0000"+
		"\u000053\u0001\u0000\u0000\u000067\u0005\u0004\u0000\u00007\u0007\u0001"+
		"\u0000\u0000\u000089\u0003\n\u0005\u00009\t\u0001\u0000\u0000\u0000:?"+
		"\u0003\f\u0006\u0000;<\u0007\u0000\u0000\u0000<>\u0003\f\u0006\u0000="+
		";\u0001\u0000\u0000\u0000>A\u0001\u0000\u0000\u0000?=\u0001\u0000\u0000"+
		"\u0000?@\u0001\u0000\u0000\u0000@\u000b\u0001\u0000\u0000\u0000A?\u0001"+
		"\u0000\u0000\u0000BG\u0003\u000e\u0007\u0000CD\u0007\u0001\u0000\u0000"+
		"DF\u0003\u000e\u0007\u0000EC\u0001\u0000\u0000\u0000FI\u0001\u0000\u0000"+
		"\u0000GE\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000H\r\u0001\u0000"+
		"\u0000\u0000IG\u0001\u0000\u0000\u0000JM\u0003\u0010\b\u0000KL\u0005\u0005"+
		"\u0000\u0000LN\u0003\u000e\u0007\u0000MK\u0001\u0000\u0000\u0000MN\u0001"+
		"\u0000\u0000\u0000N\u000f\u0001\u0000\u0000\u0000OW\u0005\u000f\u0000"+
		"\u0000PW\u0005\u0010\u0000\u0000QR\u0005\u0003\u0000\u0000RS\u0003\b\u0004"+
		"\u0000ST\u0005\u0004\u0000\u0000TW\u0001\u0000\u0000\u0000UW\u0003\u0012"+
		"\t\u0000VO\u0001\u0000\u0000\u0000VP\u0001\u0000\u0000\u0000VQ\u0001\u0000"+
		"\u0000\u0000VU\u0001\u0000\u0000\u0000W\u0011\u0001\u0000\u0000\u0000"+
		"Xa\u0005\n\u0000\u0000Y^\u0003\b\u0004\u0000Z[\u0005\f\u0000\u0000[]\u0003"+
		"\b\u0004\u0000\\Z\u0001\u0000\u0000\u0000]`\u0001\u0000\u0000\u0000^\\"+
		"\u0001\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_b\u0001\u0000\u0000"+
		"\u0000`^\u0001\u0000\u0000\u0000aY\u0001\u0000\u0000\u0000ab\u0001\u0000"+
		"\u0000\u0000bc\u0001\u0000\u0000\u0000cd\u0005\u000b\u0000\u0000d\u0013"+
		"\u0001\u0000\u0000\u0000\t\u0017%3?GMV^a";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}