package lispy.interpreter;

import Expr.AddExpr;
import Expr.Expr;
import Expr.IntLiteral;
import Expr.SubExpr;
import Value.IntVal;
import Value.Value;

public class InterpreterLint {
    public Value eval(Expr expr) {
        return switch (expr) {
            case IntLiteral(var v) -> new IntVal(v);

            case AddExpr(var l, var r) -> {
                int a = Value.asInt(eval(l));
                int b = Value.asInt(eval(r));
                yield new IntVal(a + b);
            }

            case SubExpr(var l, var r) -> {
                int a = Value.asInt(eval(l));
                int b = Value.asInt(eval(r));
                yield new IntVal(a - b);
            }

            default -> throw new RuntimeException("unexpected expression: " + expr);
        };
    }
}
