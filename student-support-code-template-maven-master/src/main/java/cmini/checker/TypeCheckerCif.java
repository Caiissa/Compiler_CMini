package cmini.checker;

import Expr.Expr;
import Expr.IntLiteral;
import Expr.BoolLiteral;
import Expr.UniSubExpr;
import Expr.AddExpr;
import Expr.SubExpr;
import Expr.MulExpr;
import Expr.DivExpr;
import Expr.LessThanExpr;
import Expr.GreaterThanExpr;
import Expr.EqualsExpr;
import Expr.NotEqualsExpr;
import Expr.VarExpr;
import Expr.BracketExpr;
import Scope.Scope;
import Scope.SemaInfo;
import statments.*;
import type.Type;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static type.BuildinType.INT;
import static type.BuildinType.BOOL;

public class TypeCheckerCif {
    protected SemaInfo sema;
    protected Scope scope;

    public SemaInfo check(List<Stmt> stmts, SemaInfo semaInfo) {
        sema = semaInfo;
        stmts.forEach(this::check);
        return sema;
    }

    protected void check(Stmt stmt) {
        scope = sema.symbols.get(stmt);

        switch (stmt) {
            case ExprStmt(Expr e) -> check(e);

            case VarDecl(String name, Type type, Optional<Expr> init) -> {
                Type declared = check(type);
                init.ifPresent(e -> {
                    Type initType = check(e);
                    checkTypes(declared, initType);
                });
            }

            case AssiStmt(VarExpr target, Expr value) -> checkTypes(check(target), check(value));

            case BlockStmt(List<Stmt> s) -> s.forEach(this::check);

            case IfStmt(Expr cond, BlockStmt ifBlock, BlockStmt elseBlock) -> {
                check(cond);
                check(ifBlock);
                check(elseBlock);
            }

            case ForStmt(VarDecl decl, Expr cond, AssiStmt assi, BlockStmt body) -> {
                check(decl);
                check(cond);
                check(assi);
                check(body);
            }

            case WhileStmt(Expr cond, BlockStmt body) -> {
                check(cond);
                check(body);
            }

            default -> throw new RuntimeException("unexpected statement [TypeCheckerLif]");
        }
    }

    protected Type check(Expr expr) {
        Type type = switch (expr) {
            case IntLiteral _ -> INT;
            case BoolLiteral _ -> BOOL;

            case UniSubExpr e -> checkNumeric(e);
            case AddExpr(Expr l, Expr r) -> checkNumeric(l, r);
            case SubExpr(Expr l, Expr r) -> checkNumeric(l, r);
            case MulExpr(Expr l, Expr r) -> checkNumeric(l, r);
            case DivExpr(Expr l, Expr r) -> checkNumeric(l, r);

            case LessThanExpr(Expr l, Expr r) -> checkComparison(l, r);
            case GreaterThanExpr(Expr l, Expr r) -> checkComparison(l, r);

            case EqualsExpr(Expr l, Expr r) -> checkEquality(l, r);
            case NotEqualsExpr(Expr l, Expr r) -> checkEquality(l, r);

            case VarExpr e -> {
                Stmt s = sema.decls.get(e).decl();
                if (s instanceof VarDecl v) yield v.type();
                throw new RuntimeException("variable expected [TypeCheckerLif]");
            }

            //Muss noch überarbeitet werden
            case BracketExpr _ -> null;

            default -> throw new RuntimeException("unexpected expression [TypeCheckerLif]");
        };
        sema.types.put(expr, type);
        return type;
    }

    protected Type check(Type type) {
        return type;
    }

    // === Helper ===

    protected Type checkNumeric(Expr e) {
        Type type = check(e);
        if(type != INT) throw new RuntimeException("numeric type expected");
        return INT;
    }

    protected Type checkNumeric(Expr lhs, Expr rhs) {
        checkNumeric(lhs);
        checkNumeric(rhs);
        return INT;
    }

    protected Type checkComparison(Expr lhs, Expr rhs) {
        checkNumeric(lhs, rhs);
        return BOOL;
    }

    protected Type checkEquality(Expr lhs, Expr rhs) {
        Type lhsType = check(lhs);
        Type rhsType = check(rhs);
        checkTypes(lhsType, rhsType);

        return BOOL;
    }

    protected void checkTypes(Type expected, Type actual) {
        if(!Objects.equals(expected, actual)) throw new RuntimeException("type mismatch [TypeCheckerLif]");
    }
}
