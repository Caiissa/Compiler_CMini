package lispy.interpreter;

import Expr.DivExpr;
import Expr.Expr;
import Expr.MulExpr;
import Expr.UniSubExpr;
import Value.IntVal;
import Value.Value;

import static Value.Value.asInt;


public class InterpreterLexpr extends InterpreterLint {

    @Override
    public Value eval(Expr expr) {
        return switch (expr) {
            case UniSubExpr(var e) -> {
                int a = asInt(eval(e));
                yield new IntVal(-a);
            }

            case MulExpr(var l, var r) -> {
                int a = asInt(eval(l));
                int b = asInt(eval(r));
                yield new IntVal(a * b);
            }

            case DivExpr(var l, var r) -> {
                int a = asInt(eval(l));
                int b = asInt(eval(r));
                if (b == 0) throw new RuntimeException("division by zero [InterpreterLexpr]");
                yield new IntVal(a / b);
            }

            default -> super.eval(expr);
        };
    }
}
