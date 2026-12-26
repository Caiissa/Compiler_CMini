package cmini.interpreter;

import Expr.Expr;
import Expr.BoolLiteral;
import Expr.LessThanExpr;
import Expr.GreaterThanExpr;
import Expr.EqualsExpr;
import Expr.NotEqualsExpr;
import Scope.Env;
import Value.Value;
import Value.BoolVal;
import Value.IntVal;
import statments.*;
import type.BuildinType;
import type.Type;

import static Value.Value.asInt;

public class InterpreterCif extends InterpreterCvar{
    @Override
    public void exec(Stmt stmt) {
        switch (stmt) {
            case IfStmt(Expr cond, BlockStmt thenbranch, BlockStmt elsebranch) -> {
                exec(isTruthy(eval(cond)) ? thenbranch : elsebranch);
            }

            case ForStmt(VarDecl decl, Expr cond, AssiStmt assi, BlockStmt body) -> {

            }

            case WhileStmt(Expr cond, BlockStmt body) -> {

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

            case EqualsExpr(var l, var r) -> new BoolVal(equalsValue(eval(l), eval(r)));

            case NotEqualsExpr(var l, var r) -> new BoolVal(!equalsValue(eval(l), eval(r)));

            default -> super.eval(expr);
        };
    }

    // === Helper ===

    @Override
    protected Value defaultFor(Type t) {
        if (t == BuildinType.BOOL) return new BoolVal(false);
        return super.defaultFor(t);
    }


    // eventual umbau nütig
    protected boolean isTruthy(Value v) {
        return switch (v) {
            case IntVal val -> val.v() != 0;
            case BoolVal val -> val.v();
            default -> true;
        };
    }

    protected boolean equalsValue(Value a, Value b) {
        return switch (a) {
            case IntVal av -> b instanceof IntVal(int v) && av.v() == v;
            case BoolVal av -> b instanceof BoolVal(boolean v) && av.v() == v;
            default -> a == b; // class types
        };
    }
}
