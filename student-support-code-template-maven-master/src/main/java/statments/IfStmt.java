package statments;

import Expr.Expr;

public record IfStmt(Expr expr, BlockStmt ifBlock, BlockStmt elseBlock) implements Stmt{}
