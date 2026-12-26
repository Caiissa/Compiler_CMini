package statments;

import Expr.Expr;
import Expr.VarExpr;

public record AssiStmt(VarExpr target, Expr value) implements Stmt {}
