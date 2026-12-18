package lispy.interpreter;

import Expr.Expr;
import Expr.VarExpr;
import Value.Value;
import Value.IntVal;
import lispy.Env;
import lispy.SemaInfo;
import lispy.statments.BlockStmt;
import lispy.statments.ExprStmt;
import lispy.statments.Stmt;
import lispy.statments.VarDecl;
import lispy.type.BuildinType;
import lispy.type.Type;

import java.util.List;

public class InterpreterLvar extends InterpreterLexpr {
    protected SemaInfo sema;
    protected Env env;
    protected Value last;

    public Value interpret(List<Stmt> stmts, SemaInfo semaInfo) {
        sema = semaInfo;
        env = sema.globalEnv;
        last = null;

        stmts.forEach(this::exec);
        return last;
    }

    // === Traversal ===

    public void exec(Stmt stmt) {
        switch (stmt) {
            case ExprStmt(var expr) -> last = eval(expr);

            case VarDecl(var name, var type, var init) -> {
                Value i = init.map(this::eval).orElseGet(() -> defaultFor(type));
                env.define(name, i);
            }

            case BlockStmt(var s) -> {
                env = new Env(env);
                s.forEach(this::exec);
                env = env.parent();
            }

            default -> throw new RuntimeException("unexpected statement");
        }
    }

    @Override
    public Value eval(Expr expr) {
        return switch (expr) {
            case VarExpr v -> {
                int depth = sema.decls.get(v).depth();
                yield env.get(v.name(), depth);
            }

            default -> super.eval(expr);
        };
    }

    // === Helper ===

    protected Value defaultFor(Type t) {
        if (t == BuildinType.INT) return new IntVal(0);
        throw new RuntimeException("(internal error) unsupported type");
    }
}
