package cmini.interpreter;


import Expr.BracketExpr;
import Expr.UniSubExpr;
import Expr.Expr;
import Expr.MulExpr;
import Expr.DivExpr;
import Value.IntVal;
import Value.Value;

public class InterpreterCexpr extends InterpreterCint {

    @Override
    public Value eval(Expr expr) {
        return switch (expr) {
            case UniSubExpr(var e) -> {
                int a = Value.asInt(eval(e));
                yield new IntVal(-a);
            }

            case BracketExpr(var e) -> {
                int a = Value.asInt(eval(e));
                yield new IntVal(a);
            }

            case MulExpr(var l, var r) -> {
                int a = Value.asInt(eval(l));
                int b = Value.asInt(eval(r));
                yield new IntVal(a * b);
            }

            case DivExpr(var l, var r) -> {
                int a = Value.asInt(eval(l));
                int b = Value.asInt(eval(r));
                if(b == 0){throw new RuntimeException("division by zero");}
                yield new IntVal(a / b);
            }

            default -> super.eval(expr);
        };
    }

}
