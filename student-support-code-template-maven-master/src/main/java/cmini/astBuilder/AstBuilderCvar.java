package cmini.astBuilder;

import Expr.Expr;
import Expr.VarExpr;
import cmini.CminiParser;
import lispy.LispyParser;
import statments.*;
import type.BuildinType;
import type.Type;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
    public Stmt visitExprStmt(CminiParser.ExprStmtContext ctx) {
        Expr expr = asExpr(visit(ctx.eform()));
        return new ExprStmt(expr);
    }

    @Override
    public Stmt visitVarDecl(CminiParser.VarDeclContext ctx) {
        Type type = visitType(ctx.type());
        String name = ctx.ID().getText();
        Optional<Expr> init = Optional.empty();

        if (ctx.eform() != null) init = Optional.of(asExpr(visit(ctx.eform())));

        return asStmt(new VarDecl(name, type, init));
    }

    @Override
    public Stmt visitAssignment(CminiParser.AssignmentContext ctx) {
        String name = ctx.ID().getText();
        Expr init = asExpr(visit(ctx.eform()));

        return asStmt(new AssiStmt(name, init));
    }

    @Override
    public Stmt visitScopeStmt(CminiParser.ScopeStmtContext ctx) {
        List<Stmt> stmts = new ArrayList<>();

        ctx.sform().stream().map(this::visit).map(this::asStmt).forEach(stmts::add);

        return new BlockStmt(stmts);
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
