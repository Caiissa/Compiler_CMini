package lispy.Resolver;

import Expr.Expr;
import Expr.BoolLiteral;
import Expr.LessThanExpr;
import Expr.GreaterThanExpr;
import Expr.EqualsExpr;
import Expr.NotEqualsExpr;
import statments.BlockStmt;
import statments.Stmt;
import statments.IfStmt;
import statments.TimesStmt;

import java.util.List;

public class NameResolverLif extends NameResolverLvar{

    @Override
    protected void resolve (Stmt stmt) {
        sema.symbols.put(stmt, scope);

        switch (stmt) {
            case IfStmt(Expr cond, BlockStmt thenbranch, BlockStmt elsebranch) -> {
                resolve(cond);
                resolve(thenbranch);
                resolve(elsebranch);
            }

            case TimesStmt(Expr times, String ID, BlockStmt block) -> {
                resolve(times);
                resolve(block);
                scope.bind(ID, stmt);
            }

            default -> super.resolve(stmt);
        }
    }

    @Override
    protected void resolve (Expr expr) {
        switch (expr) {
            case BoolLiteral _ -> {}

            case LessThanExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case GreaterThanExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case EqualsExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case NotEqualsExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            default -> super.resolve(expr);
        }
    }
}
