package cmini;


import Expr.Expr;
import Value.Value;

import cmini.interpreter.InterpreterCexpr;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import java.util.Scanner;

public class Main {

    static Value run(String source) {
        var input = CharStreams.fromString(source);
        var lexer = new CminiLexer(input);
        var tokens = new CommonTokenStream(lexer);

        var parser = new CminiParser(tokens);
        var tree = parser.cexpr();

        Expr e = new CminiAstBuilderLexpr().visitCexpr(tree);
        return  new InterpreterCexpr().eval(e);
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println(run(String.join(" ", args)));
            return;
        }
        Scanner in = new Scanner(System.in);
        System.out.print("lint> ");
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.isBlank()) break;
            try {
                System.out.println(run(line));
            } catch (RuntimeException e) {
                System.out.println("error: " + e.getMessage());
            }
            System.out.print("lint> ");
        }
    }
}
