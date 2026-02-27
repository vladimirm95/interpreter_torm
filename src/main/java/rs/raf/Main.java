package rs.raf;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import rs.raf.tormentor.Parser;
import rs.raf.tormentor.Scanner;
import rs.raf.tormentor.Tormentor;
import rs.raf.tormentor.TypeCheck;
import rs.raf.tormentor.ast.ASTPrettyPrinter;
import rs.raf.tormentor.ast.CSTtoASTConverter;
import rs.raf.tormentor.ast.StatementList;
import rs.raf.tormentor.compiler.Compiler;
import rs.raf.tormentor.vm.VM;
import rs.raf.utils.PrettyPrint;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final Tormentor tormentor = new Tormentor();
    private static final CSTtoASTConverter treeProcessor
            = new CSTtoASTConverter(tormentor);
    private static final Compiler compiler = new Compiler(tormentor);
    private static final VM vm = new VM(tormentor);

    public static void main(String[] args) throws IOException {
        if (args.length == 1) {
            System.out.println(args[0]);
            runFile(args[0]);
        } else {
            runPrompt();
        }
    }

    private static void runFile(String path) throws IOException {
        run(CharStreams.fromFileName(path));
        if (tormentor.hadError()) System.exit(65);
        if (tormentor.hadRuntimeError()) System.exit(70);
    }

    private static void runPrompt() throws IOException {
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        while (true) {
            System.out.print("> ");
            String line = reader.readLine();

            if (line == null || line.equalsIgnoreCase("exit")) {
                /* Terminate the possibly EOF line.  */
                System.out.println();
                break;
            }

            tormentor.setHadError(false);
            tormentor.setHadRuntimeError(false);
            run(CharStreams.fromString(line));
        }
    }

    private static void run(CharStream source) {
        Scanner scanner = new Scanner(tormentor);
        var tokens = scanner.getTokens(source);

        if (tormentor.hadError()) {
            System.out.print("> ");
            return;
        }

        Parser parser = new Parser(tormentor);
        var tree = parser.getSyntaxTree(tokens);

        /* ANTLR error recovers, so lets print it in its error recovered
           form.  */
        System.out.println("Syntax Tree: " + PrettyPrint.prettyPrintTree(tree, parser.getTormentorParser().getRuleNames()));

        if (tormentor.hadError()) {
            System.out.print("> ");
            return;
        }

        System.out.println("AST:");
        var pp = new ASTPrettyPrinter(System.out);
        var program = (StatementList) tree.accept(treeProcessor);
        program.prettyPrint(pp);
        if (tormentor.hadError()) {
            System.out.print("> ");
            return;
        }

        new TypeCheck(tormentor).typeCheck(program);
        System.out.println("tAST:");
        program.prettyPrint(pp);
        if (tormentor.hadError()) {
            System.out.print("> ");
        }

        var byteCode = compiler.compileInput(program);
        tormentor.printNewAssembly(System.out, byteCode);
        assert !tormentor.hadError();

        vm.run(byteCode);
    }
}