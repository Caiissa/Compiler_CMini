package lispy;

import Scope.SemaInfo;
import lispy.Resolver.NameResolverLif;
import lispy.astBuilder.AstBuilderLif;
import lispy.checker.TypeCheckerLif;
import lispy.interpreter.InterpreterLif;
import statments.Stmt;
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

        List<Stmt> stmts = new AstBuilderLif().visitLvar(tree);

        SemaInfo semaInfo = new NameResolverLif().resolve(stmts, new SemaInfo());

        semaInfo = new TypeCheckerLif().check(stmts, semaInfo);

        var interpreter = new InterpreterLif();

        return interpreter.interpret(stmts, semaInfo);
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println(run(String.join(" ", args)));
            return;
        }
        Scanner in = new Scanner(System.in);
        System.out.printf("lint> %n");
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.isBlank()) break;
            try {
                System.out.println(run(line));
            } catch (RuntimeException e) {
                System.out.println("error: " + e.getMessage());
            }
            System.out.printf("lint> %n");
        }
    }
}
