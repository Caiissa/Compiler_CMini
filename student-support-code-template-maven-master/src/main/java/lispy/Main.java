package lispy;

import lispy.astBuilder.LispyAstBuilderLvar;
import lispy.interpreter.InterpreterLvar;
import lispy.statments.Stmt;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import Value.Value;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Value run(String source) {
        var input = CharStreams.fromString(source);
        var lexer = new LispyLexer(input);
        var tokens = new CommonTokenStream(lexer);

        var parser = new LispyParser(tokens);
        var tree = parser.lvar();

        List<Stmt> stmts = new LispyAstBuilderLvar().visitLvar(tree);

        SemaInfo semaInfo = new NameResolverLvar().resolve(stmts, new SemaInfo());

        var interpreter = new InterpreterLvar();

        return interpreter.interpret(stmts, semaInfo);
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
