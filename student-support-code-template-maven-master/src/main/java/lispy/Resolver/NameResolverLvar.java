package lispy.Resolver;

import Expr.Expr;
import Expr.IntLiteral;
import Expr.AddExpr;
import Expr.SubExpr;
import Expr.MulExpr;
import Expr.DivExpr;
import Expr.VarExpr;
import Expr.UniSubExpr;

import Scope.Scope;
import Scope.SemaInfo;
import statments.*;
import type.Type;

import java.util.List;

public class NameResolverLvar {
    protected SemaInfo sema;
    protected Scope scope;

    protected void resolve(List<Stmt> stmts) {
        stmts.forEach(this::resolve);
    }

    protected void resolve(Stmt stmt) {
        sema.symbols.put(stmt, scope);

        switch (stmt) {
            case ExprStmt(var e) -> resolve(e);

            case VarDecl(var name, var type, var init) -> {
                init.ifPresent(this::resolve);
                resolve(type);
                scope.bind(name, stmt);
            }

            case BlockStmt(var s) -> {
                scope = new Scope(scope);
                s.forEach(this::resolve);
                scope = scope.parent();
            }
            default -> throw new RuntimeException("unexpected statement");
        }
    }

    protected void resolve(Expr expr) {
        switch (expr) {
            case IntLiteral _ -> {}

            case UniSubExpr(var l) -> List.of(l).forEach(this::resolve);

            case AddExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case SubExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case MulExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case DivExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case VarExpr e -> {
                var res = scope.resolve(e.name());
                sema.decls.put(e, res);
            }

            default -> throw new RuntimeException("unexpected expression [NameResolverLver : 67]");
        }
    }

    public SemaInfo resolve(List<Stmt> stmts, SemaInfo semaInfo) {
        sema = semaInfo;  scope = sema.globalScope;
        stmts.forEach(this::resolve);
        return sema;
    }

    protected void resolve(Type type){

    }
}
