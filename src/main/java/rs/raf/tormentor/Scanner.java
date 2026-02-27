package rs.raf.tormentor;


import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Lexer;
import tormentor.parser.TormentorLexer;

public class Scanner {
    private final Tormentor compiler;

    public Scanner(Tormentor compiler) {
        this.compiler = compiler;
    }

    public Lexer getTokens(CharStream chars) {
        var lex = new TormentorLexer(chars);
        lex.removeErrorListeners();
        lex.addErrorListener(compiler.errorListener());
        return lex;
    }
}