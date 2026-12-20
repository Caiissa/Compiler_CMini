package lispy;

import Expr.Expr;
import Expr.IntLiteral;
import Expr.AddExpr;
import Expr.SubExpr;
import Expr.MulExpr;
import Expr.DivExpr;
import Expr.VarExpr;
import Expr.UniSubExpr;

import Resolver.Resolution;
import Resolver.Scope;
import Resolver.SemaInfo;
import statments.BlockStmt;
import statments.ExprStmt;
import statments.Stmt;
import statments.VarDecl;
import type.Type;

import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public class LintNameResolverLvar {
    protected SemaInfo sema;
    protected Scope scope;

    public Map<Stmt, Scope> symbols = new IdentityHashMap<>();
    public Map<Expr, Resolution> decls = new IdentityHashMap<>();

    public void resolve(List<Stmt> stmts) {
        stmts.forEach(this::resolve);
    }

    protected void resolve(Stmt stmt) {
        sema.symbols.put(stmt, scope);

        switch (stmt) {
            case ExprStmt(var e) -> resolve(e);

            case VarDecl(var name, var type, var init) -> {
                init.ifPresent(this::resolve);  resolve(type);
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

            case AddExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case SubExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case MulExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case DivExpr(var l, var r) -> List.of(l, r).forEach(this::resolve);

            case VarExpr e -> {
                var res = scope.resolve(e.name());
                decls.put(e, res);
            }

            case UniSubExpr(var l) -> List.of(l).forEach(this::resolve);

            default -> throw new RuntimeException("unexpected expression");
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
