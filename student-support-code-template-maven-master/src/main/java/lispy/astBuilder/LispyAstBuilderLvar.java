package lispy.astBuilder;

import Expr.Expr;
import Expr.VarExpr;

import lispy.LispyParser;
import lispy.statments.ExprStmt;
import lispy.statments.Stmt;

import lispy.type.Type;
import lispy.type.BuildinType;

import java.util.List;

public class LispyAstBuilderLvar extends LispyAstBuilderLexpr {
    @Override
    public List<Stmt> visitLvar(LispyParser.LvarContext ctx) {
        return ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
    }

    @Override
    public Expr visitVarExpr(LispyParser.VarExprContext ctx) {
        return new VarExpr(ctx.ID().getText());
    }

    @Override
    public Stmt visitVarDecl(LispyParser.VarDeclContext ctx) {
        return asStmt(visit(ctx.binding()));
    }

    @Override
    public Stmt visitExprStmt(LispyParser.ExprStmtContext ctx) {
        Expr expr = asExpr(visit(ctx.eform()));
        return new ExprStmt(expr);
    }

    @Override
    public Type visitType(LispyParser.TypeContext ctx) {
        if (ctx.getText().equals("int")) return BuildinType.INT;
        throw new RuntimeException("'int' type expected");
    }

    private Stmt asStmt(Object o) {
        if (o instanceof Stmt s) return s;
        throw new RuntimeException("statment expected");
    }
}
