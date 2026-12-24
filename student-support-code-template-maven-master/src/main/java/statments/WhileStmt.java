package statments;

import Expr.Expr;

public record WhileStmt(Expr cond, BlockStmt body) implements Stmt {}
