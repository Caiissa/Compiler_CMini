package statments;

import Expr.Expr;

public record AssiStmt(String name, Expr init) implements Stmt {}
