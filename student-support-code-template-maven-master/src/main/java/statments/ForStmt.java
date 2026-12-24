package statments;

import Expr.Expr;

public record ForStmt(VarDecl decl, Expr cond, AssiStmt assi, BlockStmt body) implements Stmt {}
