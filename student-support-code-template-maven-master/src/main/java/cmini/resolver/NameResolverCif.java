package cmini.resolver;

import Expr.Expr;
import Expr.BoolLiteral;
import Expr.LessThanExpr;
import Expr.GreaterThanExpr;
import Expr.EqualsExpr;
import Expr.NotEqualsExpr;
import Scope.Scope;
import statments.*;

import java.util.List;

public class NameResolverCif extends NameResolverCvar {

    @Override
    protected void resolve (Stmt stmt) {
        sema.symbols.put(stmt, scope);

        switch (stmt) {
            case IfStmt(Expr cond, BlockStmt thenbranch, BlockStmt elsebranch) -> {
                resolve(cond);
                resolve(thenbranch);
                resolve(elsebranch);
            }

            case ForStmt(VarDecl decl, Expr cond, AssiStmt assi, BlockStmt body) -> {
                beginScope();
                resolve(decl);
                resolve(cond);
                resolve(assi);
                resolve(body);
                endScope();
            }

            case WhileStmt(Expr cond, BlockStmt body) -> {
                beginScope();
                resolve(cond);
                resolve(body);
                endScope();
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


    protected void beginScope() {
        scope = new Scope(scope);
    }

    protected void endScope() {
        if (scope.parent() == null) throw new RuntimeException("no parent scope available [NameResolverLif]");
        scope = scope.parent();
    }
}
