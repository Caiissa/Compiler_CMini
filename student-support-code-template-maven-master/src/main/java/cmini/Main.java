package cmini;


import Scope.SemaInfo;
import Value.Value;

import cmini.astBuilder.AstBuilderCvar;
import cmini.interpreter.InterpreterCvar;
import cmini.resolver.NameResolverCvar;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import statments.Stmt;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Value run(String source) {
        var input = CharStreams.fromString(source);
        var lexer = new CminiLexer(input);
        var tokens = new CommonTokenStream(lexer);

        var parser = new CminiParser(tokens);
        var tree = parser.cvar();

        List<Stmt> stmts = new AstBuilderCvar().visitCvar(tree);

        SemaInfo semaInfo = new NameResolverCvar().resolve(stmts, new SemaInfo());

        var interpreter = new InterpreterCvar();

        return interpreter.interpret(stmts, semaInfo);
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println(run(String.join(" ", args)));
            return;
        }
        Scanner in = new Scanner(System.in);
        System.out.printf("c> %n");
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.isBlank()) break;
            try {
                System.out.println(run(line));
            } catch (RuntimeException e) {
                System.out.println("error: " + e.getMessage());
            }
            System.out.printf("c> %n");
        }
    }
}
