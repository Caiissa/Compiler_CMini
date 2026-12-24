package cmini.astBuilder;


import Expr.Expr;
import Expr.BoolLiteral;
import Expr.LessThanExpr;
import Expr.GreaterThanExpr;
import Expr.EqualsExpr;
import Expr.NotEqualsExpr;
import cmini.CminiParser;
import lispy.LispyParser;
import statments.*;

import java.util.List;

public class AstBuilderCif extends AstBuilderCvar {
    @Override
    public List<Stmt> visitCif(CminiParser.CifContext ctx) {
        return ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
    }

    @Override
    public Expr visitBoolLit(CminiParser.BoolLitContext ctx) {
        boolean value = Boolean.parseBoolean(ctx.BOOL().getText());
        return new BoolLiteral(value);
    }

    @Override
    public Expr visitLessThanExpr(CminiParser.LessThanExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(LessThanExpr::new).orElseThrow();
    }

    @Override
    public Expr visitGreaterThanExpr(CminiParser.GreaterThanExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(GreaterThanExpr::new).orElseThrow();
    }

    @Override
    public Expr visitEqualsExpr(CminiParser.EqualsExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(EqualsExpr::new).orElseThrow();
    }

    @Override
    public Expr visitNotEqualsExpr(CminiParser.NotEqualsExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(NotEqualsExpr::new).orElseThrow();
    }

    @Override
    public Stmt visitIfStmt(CminiParser.IfStmtContext ctx) {
        Expr cond = asExpr(visit(ctx.eform()));

        List<Stmt> thanStmt = ctx.thenBranch().sform().stream().map(this::visit).map(this::asStmt).toList();
        BlockStmt thanBlock = new BlockStmt(thanStmt);

        BlockStmt elseBlock = new BlockStmt(List.of());
        if (ctx.elseBranch() != null) {
            List<Stmt> elseStmt = ctx.elseBranch().sform().stream().map(this::visit).map(this::asStmt).toList();
            elseBlock = new BlockStmt(elseStmt);
        }

        return new IfStmt(cond, thanBlock, elseBlock);
    }

    // Sollte man den Cast try()

    @Override
    public Stmt visitForStmt(CminiParser.ForStmtContext ctx) {
        Stmt declStmt = asStmt(visit(ctx.varDecl()));
        VarDecl decl = (VarDecl) declStmt;

        Expr cond = asExpr(visit(ctx.eform()));

        Stmt assiStmt = asStmt(visit(ctx.assignment()));
        AssiStmt assi = (AssiStmt) assiStmt;

        List<Stmt> stmts = ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
        BlockStmt body = new BlockStmt(stmts);

        return new ForStmt(decl, cond, assi, body);
    }

    @Override
    public Stmt visitWhileStmt(CminiParser.WhileStmtContext ctx) {
        Expr cond = asExpr(visit(ctx.eform()));

        List<Stmt> stmts = ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
        BlockStmt body = new BlockStmt(stmts);
        
        return new WhileStmt(cond, body);
    }
}
