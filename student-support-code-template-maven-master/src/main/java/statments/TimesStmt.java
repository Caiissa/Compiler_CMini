package statments;

import Expr.Expr;

public record TimesStmt(Expr expr, String ID, BlockStmt block) implements Stmt {}
