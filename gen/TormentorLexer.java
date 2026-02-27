// Generated from C:/Users/Vlade/Desktop/Tormentor/src/main/antlr4/tormentor/parser/Tormentor.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class TormentorLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, LEFT_PAREN=3, RIGHT_PAREN=4, CARET=5, STAR=6, SLASH=7, 
		PLUS=8, MINUS=9, VECTOR_OPEN=10, VECTOR_CLOSE=11, COMMA=12, EQUAL=13, 
		PRINT=14, NUMBER=15, IDENTIFIER=16, SPACES=17, COMMENT=18, LINE_COMMENT=19;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "DIGIT", "LEFT_PAREN", "RIGHT_PAREN", "CARET", "STAR", 
			"SLASH", "PLUS", "MINUS", "VECTOR_OPEN", "VECTOR_CLOSE", "COMMA", "EQUAL", 
			"PRINT", "NUMBER", "IDENTIFIER", "SPACES", "COMMENT", "LINE_COMMENT"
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


	public TormentorLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Tormentor.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0013\u0081\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001"+
		"\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000f\u0003\u000fO\b\u000f\u0001\u000f\u0004\u000f"+
		"R\b\u000f\u000b\u000f\f\u000fS\u0001\u000f\u0001\u000f\u0004\u000fX\b"+
		"\u000f\u000b\u000f\f\u000fY\u0003\u000f\\\b\u000f\u0001\u0010\u0001\u0010"+
		"\u0005\u0010`\b\u0010\n\u0010\f\u0010c\t\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0005\u0012m\b\u0012\n\u0012\f\u0012p\t\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0005\u0013{\b\u0013\n\u0013\f\u0013~\t\u0013\u0001\u0013"+
		"\u0001\u0013\u0001n\u0000\u0014\u0001\u0001\u0003\u0002\u0005\u0000\u0007"+
		"\u0003\t\u0004\u000b\u0005\r\u0006\u000f\u0007\u0011\b\u0013\t\u0015\n"+
		"\u0017\u000b\u0019\f\u001b\r\u001d\u000e\u001f\u000f!\u0010#\u0011%\u0012"+
		"\'\u0013\u0001\u0000\u0005\u0001\u000009\u0003\u0000AZ__az\u0004\u0000"+
		"09AZ__az\n\u0000\t\r  \u0085\u0085\u00a0\u00a0\u1680\u1680\u2000\u200a"+
		"\u2028\u2029\u202f\u202f\u205f\u205f\u3000\u3000\u0002\u0000\n\n\r\r\u0086"+
		"\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000"+
		"\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000"+
		"\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f"+
		"\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013"+
		"\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017"+
		"\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b"+
		"\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f"+
		"\u0001\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000"+
		"\u0000\u0000\u0000%\u0001\u0000\u0000\u0000\u0000\'\u0001\u0000\u0000"+
		"\u0000\u0001)\u0001\u0000\u0000\u0000\u0003+\u0001\u0000\u0000\u0000\u0005"+
		"/\u0001\u0000\u0000\u0000\u00071\u0001\u0000\u0000\u0000\t3\u0001\u0000"+
		"\u0000\u0000\u000b5\u0001\u0000\u0000\u0000\r7\u0001\u0000\u0000\u0000"+
		"\u000f9\u0001\u0000\u0000\u0000\u0011;\u0001\u0000\u0000\u0000\u0013="+
		"\u0001\u0000\u0000\u0000\u0015?\u0001\u0000\u0000\u0000\u0017A\u0001\u0000"+
		"\u0000\u0000\u0019C\u0001\u0000\u0000\u0000\u001bE\u0001\u0000\u0000\u0000"+
		"\u001dG\u0001\u0000\u0000\u0000\u001fN\u0001\u0000\u0000\u0000!]\u0001"+
		"\u0000\u0000\u0000#d\u0001\u0000\u0000\u0000%h\u0001\u0000\u0000\u0000"+
		"\'v\u0001\u0000\u0000\u0000)*\u0005;\u0000\u0000*\u0002\u0001\u0000\u0000"+
		"\u0000+,\u0005l\u0000\u0000,-\u0005e\u0000\u0000-.\u0005t\u0000\u0000"+
		".\u0004\u0001\u0000\u0000\u0000/0\u0007\u0000\u0000\u00000\u0006\u0001"+
		"\u0000\u0000\u000012\u0005(\u0000\u00002\b\u0001\u0000\u0000\u000034\u0005"+
		")\u0000\u00004\n\u0001\u0000\u0000\u000056\u0005^\u0000\u00006\f\u0001"+
		"\u0000\u0000\u000078\u0005*\u0000\u00008\u000e\u0001\u0000\u0000\u0000"+
		"9:\u0005/\u0000\u0000:\u0010\u0001\u0000\u0000\u0000;<\u0005+\u0000\u0000"+
		"<\u0012\u0001\u0000\u0000\u0000=>\u0005-\u0000\u0000>\u0014\u0001\u0000"+
		"\u0000\u0000?@\u0005<\u0000\u0000@\u0016\u0001\u0000\u0000\u0000AB\u0005"+
		">\u0000\u0000B\u0018\u0001\u0000\u0000\u0000CD\u0005,\u0000\u0000D\u001a"+
		"\u0001\u0000\u0000\u0000EF\u0005=\u0000\u0000F\u001c\u0001\u0000\u0000"+
		"\u0000GH\u0005p\u0000\u0000HI\u0005r\u0000\u0000IJ\u0005i\u0000\u0000"+
		"JK\u0005n\u0000\u0000KL\u0005t\u0000\u0000L\u001e\u0001\u0000\u0000\u0000"+
		"MO\u0005-\u0000\u0000NM\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000"+
		"OQ\u0001\u0000\u0000\u0000PR\u0003\u0005\u0002\u0000QP\u0001\u0000\u0000"+
		"\u0000RS\u0001\u0000\u0000\u0000SQ\u0001\u0000\u0000\u0000ST\u0001\u0000"+
		"\u0000\u0000T[\u0001\u0000\u0000\u0000UW\u0005.\u0000\u0000VX\u0003\u0005"+
		"\u0002\u0000WV\u0001\u0000\u0000\u0000XY\u0001\u0000\u0000\u0000YW\u0001"+
		"\u0000\u0000\u0000YZ\u0001\u0000\u0000\u0000Z\\\u0001\u0000\u0000\u0000"+
		"[U\u0001\u0000\u0000\u0000[\\\u0001\u0000\u0000\u0000\\ \u0001\u0000\u0000"+
		"\u0000]a\u0007\u0001\u0000\u0000^`\u0007\u0002\u0000\u0000_^\u0001\u0000"+
		"\u0000\u0000`c\u0001\u0000\u0000\u0000a_\u0001\u0000\u0000\u0000ab\u0001"+
		"\u0000\u0000\u0000b\"\u0001\u0000\u0000\u0000ca\u0001\u0000\u0000\u0000"+
		"de\u0007\u0003\u0000\u0000ef\u0001\u0000\u0000\u0000fg\u0006\u0011\u0000"+
		"\u0000g$\u0001\u0000\u0000\u0000hi\u0005/\u0000\u0000ij\u0005*\u0000\u0000"+
		"jn\u0001\u0000\u0000\u0000km\t\u0000\u0000\u0000lk\u0001\u0000\u0000\u0000"+
		"mp\u0001\u0000\u0000\u0000no\u0001\u0000\u0000\u0000nl\u0001\u0000\u0000"+
		"\u0000oq\u0001\u0000\u0000\u0000pn\u0001\u0000\u0000\u0000qr\u0005*\u0000"+
		"\u0000rs\u0005/\u0000\u0000st\u0001\u0000\u0000\u0000tu\u0006\u0012\u0000"+
		"\u0000u&\u0001\u0000\u0000\u0000vw\u0005/\u0000\u0000wx\u0005/\u0000\u0000"+
		"x|\u0001\u0000\u0000\u0000y{\b\u0004\u0000\u0000zy\u0001\u0000\u0000\u0000"+
		"{~\u0001\u0000\u0000\u0000|z\u0001\u0000\u0000\u0000|}\u0001\u0000\u0000"+
		"\u0000}\u007f\u0001\u0000\u0000\u0000~|\u0001\u0000\u0000\u0000\u007f"+
		"\u0080\u0006\u0013\u0000\u0000\u0080(\u0001\u0000\u0000\u0000\b\u0000"+
		"NSY[an|\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}