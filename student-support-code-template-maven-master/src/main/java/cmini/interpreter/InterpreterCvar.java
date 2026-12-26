package cmini.interpreter;

import Expr.Expr;
import Expr.VarExpr;
import Scope.Env;
import Scope.SemaInfo;
import Value.Value;
import statments.*;
import type.BuildinType;
import type.Type;
import Value.IntVal;

import java.util.List;
import java.util.Optional;

public class InterpreterCvar extends InterpreterCexpr{
    protected SemaInfo sema;
    protected Env env;
    protected Value last;

    public Value interpret(List<Stmt> stmts, SemaInfo semaInfo){
        sema = semaInfo;
        env = sema.globalEnv;
        last = null;

        stmts.forEach(this::exec);
        return last;
    }

    public void exec(Stmt stmt){
        switch (stmt) {
            case ExprStmt(Expr expr) -> last = eval(expr);

            case VarDecl(String name, Type type, Optional<Expr> init) -> {
                Value i = init.map(this::eval).orElseGet(() -> defaultFor(type));
                env.define(name, i);
            }

            case AssiStmt(VarExpr target, Expr value) -> {
                int depth = sema.decls.get(target).depth();
                env.assign(target.name(), depth, eval(value));
            }

            case BlockStmt(List<Stmt> s) -> {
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

    // INT hat keinen Default Type in C

    protected Value defaultFor(Type t) {
        if (t == BuildinType.INT) return new IntVal(0);
        throw new RuntimeException("(internal error) unsupported type");
    }
}
