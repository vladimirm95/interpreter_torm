package rs.raf.tormentor;


import lombok.Getter;

import org.antlr.v4.runtime.*;
import tormentor.parser.TormentorParser;
import tormentor.parser.TormentorParser.*;

public class Parser {
    private final Tormentor compiler;

    @Getter
    private TormentorParser tormentorParser;

    public Parser(Tormentor compiler) {
        this.compiler = compiler;
    }

    public StartContext getSyntaxTree(Lexer tokens) {
        CommonTokenStream tokenStream = new CommonTokenStream(tokens);
        tormentorParser = new TormentorParser(tokenStream);
        tormentorParser.removeErrorListeners();
        tormentorParser.addErrorListener(compiler.errorListener());

        return tormentorParser.start();
    }

}
