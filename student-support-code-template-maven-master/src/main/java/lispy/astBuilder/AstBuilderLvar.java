package lispy.astBuilder;

import Expr.Expr;
import Expr.VarExpr;

import lispy.LispyParser;
import statments.BlockStmt;
import statments.ExprStmt;
import statments.Stmt;

import statments.VarDecl;
import type.Type;
import type.BuildinType;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// (def x : int 10) wird als IntLiteral erkannt. Alles vor der Zahl wird durch binding auf NULL gesetzt.
// (def x : int) wird 'int' als NULL zurückgegeben. Alles andere davor wurde auch NULL gesetzt.
// Vermutlich muss binding überschrieben werden, weil sie per default nur den letzen Wert zurückgibt und wenn dieser unbekannt ist ist er = NULL

public class AstBuilderLvar extends AstBuilderLexpr {
    @Override
    public List<Stmt> visitLvar(LispyParser.LvarContext ctx) {
        return ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
    }

    @Override
    public Expr visitVarExpr(LispyParser.VarExprContext ctx) {
        return new VarExpr(ctx.ID().getText());
    }

    @Override
    public Stmt visitExprStmt(LispyParser.ExprStmtContext ctx) {
        Expr expr = asExpr(visit(ctx.eform()));
        return new ExprStmt(expr);
    }

    @Override
    public Stmt visitVarDecl(LispyParser.VarDeclContext ctx) {
        return asStmt(visit(ctx.binding()));
    }

    @Override
    public Stmt visitLetStmt(LispyParser.LetStmtContext ctx) {
        List<Stmt> stmts = new ArrayList<>();

        ctx.letBinding().stream().map(this::visit).map(this::asStmt).forEach(stmts::add);
        ctx.sform().stream().map(this::visit).map(this::asStmt).forEach(stmts::add);

        return new BlockStmt(stmts);
    }

    @Override
    public Stmt visitLetBinding(LispyParser.LetBindingContext ctx) {
        return asStmt(visit(ctx.binding()));
    }

    @Override
    public VarDecl visitBinding(LispyParser.BindingContext b) {
        String name = b.ID().getText();
        Type type = visitType(b.type());

        Optional<Expr> init = Optional.empty();
        if (b.eform() != null) init = Optional.of(asExpr(visit(b.eform())));

        return new VarDecl(name, type, init);
    }

    @Override
    public Type visitType(LispyParser.TypeContext ctx) {
        if (ctx.getText().equals("int")) return BuildinType.INT;
        throw new RuntimeException("'int' type expected");
    }

    private Stmt asStmt(Object o) {
        if (o instanceof Stmt s) return s;
        if (o instanceof Expr e) return new ExprStmt(e);
        throw new RuntimeException("statment expected");
    }
}
