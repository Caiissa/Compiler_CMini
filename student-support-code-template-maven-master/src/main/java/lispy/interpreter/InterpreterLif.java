package lispy.interpreter;

import Expr.Expr;
import Expr.LessThanExpr;
import Expr.GreaterThanExpr;
import Expr.EqualsExpr;
import Expr.NotEqualsExpr;
import Expr.BoolLiteral;
import Scope.Env;
import Value.Value;
import Value.BoolVal;
import Value.IntVal;
import statments.*;
import type.BuildinType;
import type.Type;

import static Value.Value.asInt;

public class InterpreterLif extends InterpreterLvar {
    @Override
    public void exec(Stmt stmt) {
        switch (stmt) {
            case IfStmt(Expr cond, BlockStmt thenbranch, BlockStmt elsebranch) -> {
                exec(isTruthy(eval(cond)) ? thenbranch : elsebranch);
            }

            case TimesStmt(Expr times, String ID, BlockStmt block) -> {
                int steps = asInt(eval(times));

                for (int i = 0; i < steps; i++) {
                    env = new Env(env);
                    env.define(ID, new IntVal(i));
                    block.stmts().forEach(this::exec);
                    env = env.parent();
                }
            }

            default -> super.exec(stmt);
        }
    }

    @Override
    public Value eval(Expr expr) {
        return switch (expr) {
            case BoolLiteral(var v) -> new BoolVal(v);

            case LessThanExpr(var l, var r) -> {
                int a = asInt(eval(l));
                int b = asInt(eval(r));
                yield new BoolVal(a < b);
            }

            case GreaterThanExpr(var l, var r) -> {
                int a = asInt(eval(l));
                int b = asInt(eval(r));
                yield new BoolVal(a > b);
            }

            case EqualsExpr(var l, var r) -> {
                int a = asInt(eval(l));
                int b = asInt(eval(r));
                yield new BoolVal(a == b);
            }

            case NotEqualsExpr(var l, var r) -> {
                int a = asInt(eval(l));
                int b = asInt(eval(r));
                yield new BoolVal(a != b);
            }

            default -> super.eval(expr);
        };
    }

    // === Helper ===

    @Override
    protected Value defaultFor(Type t) {
        if (t == BuildinType.BOOL) return new BoolVal(false);
        return super.defaultFor(t);
    }

    protected boolean isTruthy(Value v) {
        return switch (v) {
            case IntVal val -> val.v() != 0;
            case BoolVal val -> val.v();
            default -> true;
        };
    }
}
