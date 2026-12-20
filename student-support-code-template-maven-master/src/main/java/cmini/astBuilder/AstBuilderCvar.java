package cmini.astBuilder;

import Expr.Expr;
import Expr.VarExpr;
import cmini.CminiParser;
import statments.ExprStmt;
import statments.Stmt;
import type.BuildinType;
import type.Type;

import java.util.List;

public class AstBuilderCvar extends AstBuilderCexpr {

    @Override
    public List<Stmt> visitCvar(CminiParser.CvarContext ctx) {
        return ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
    }

    @Override
    public Expr visitVarExpr(CminiParser.VarExprContext ctx) {
        return new VarExpr(ctx.ID().getText());
    }

    @Override
    public Stmt visitVarDecl(CminiParser.VarDeclContext ctx) {
        return asStmt(visit(ctx.binding()));
    }

    @Override
    public Stmt visitExprStmt(CminiParser.ExprStmtContext ctx) {
        Expr expr = asExpr(visit(ctx.eform()));
        return new ExprStmt(expr);
    }

    @Override
    public Type visitType(CminiParser.TypeContext ctx) {
        if (ctx.getText().equals("int")) return BuildinType.INT;
        throw new RuntimeException("'int' type expected");
    }

    private Stmt asStmt(Object o) {
        if (o instanceof Stmt s) return s;
        throw new RuntimeException("statment expected");
    }
}
