package statments;

import Expr.Expr;

public record ExprStmt(Expr expr) implements Stmt {}
