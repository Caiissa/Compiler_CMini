package cmini;

import Expr.*;

import java.util.List;

public class CminiAstBuilderLexpr extends CminiBaseVisitor<Object> {

    @Override
    public Expr visitCexpr(CminiParser.CexprContext ctx){
        return asExpr(visit(ctx.eform()));
    }

    @Override
    public Expr visitUnaryMinusExpr(CminiParser.UnaryMinusExprContext ctx) {
        return new UniSubExpr(asExpr(visit(ctx.eform())));
    }

    @Override
    public Expr visitAtomExpr(CminiParser.AtomExprContext ctx) {
        int value = Integer.parseInt(ctx.atom().INT().getText());
        return new IntLiteral(value);
    }

    @Override
    public Expr visitBracketExpr(CminiParser.BracketExprContext ctx) {
        return new BracketExpr(asExpr(visit(ctx.eform())));
    }

    @Override
    public Expr visitAddExpr(CminiParser.AddExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(AddExpr::new).orElseThrow();
    }

    @Override
    public Expr visitSubExpr(CminiParser.SubExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(SubExpr::new).orElseThrow();
    }

    @Override
    public Expr visitMulExpr(CminiParser.MulExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(MulExpr::new).orElseThrow();
    }

    @Override
    public Expr visitDivExpr(CminiParser.DivExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(DivExpr::new).orElseThrow();
    }

    private Expr asExpr(Object o) {
        if (o instanceof Expr e) return e;
        throw new RuntimeException("expression expected");
    }

}
