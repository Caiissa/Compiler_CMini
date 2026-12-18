package lispy.statments;

import Expr.Expr;

public record ExprStmt(Expr expr) implements Stmt {}
