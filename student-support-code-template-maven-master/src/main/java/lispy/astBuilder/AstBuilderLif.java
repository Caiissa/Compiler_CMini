package lispy.astBuilder;

import Expr.Expr;
import Expr.BoolLiteral;
import Expr.LessThanExpr;
import Expr.GreaterThanExpr;
import Expr.EqualsExpr;
import Expr.NotEqualsExpr;
import lispy.LispyParser;
import statments.BlockStmt;
import statments.Stmt;
import statments.IfStmt;
import statments.TimesStmt;

import java.util.List;

public class AstBuilderLif extends AstBuilderLvar{
    @Override
    public List<Stmt> visitLif(LispyParser.LifContext ctx) {
        return ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
    }

    @Override
    public Expr visitBoolLit(LispyParser.BoolLitContext ctx) {
        boolean value = Boolean.parseBoolean(ctx.BOOL().getText());
        return new BoolLiteral(value);
    }

    @Override
    public Expr visitLessThanExpr(LispyParser.LessThanExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(LessThanExpr::new).orElseThrow();
    }

    @Override
    public Expr visitGreaterThanExpr(LispyParser.GreaterThanExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(GreaterThanExpr::new).orElseThrow();
    }

    @Override
    public Expr visitEqualsExpr(LispyParser.EqualsExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(EqualsExpr::new).orElseThrow();
    }

    @Override
    public Expr visitNotEqualsExpr(LispyParser.NotEqualsExprContext ctx) {
        List<Expr> ops = ctx.eform().stream().map(this::visit).map(this::asExpr).toList();
        return ops.stream().reduce(NotEqualsExpr::new).orElseThrow();
    }

    @Override
    public Stmt visitIfStmt(LispyParser.IfStmtContext ctx) {
        Expr cond  = asExpr(visit(ctx.eform()));

        List<Stmt> thanStmt = ctx.thenBranch().sform().stream().map(this::visit).map(this::asStmt).toList();
        BlockStmt thanBlock = new BlockStmt(thanStmt);

        BlockStmt elseBlock = new BlockStmt(List.of());
        if (ctx.elseBranch() != null) {
            List<Stmt> elseStmt = ctx.elseBranch().sform().stream().map(this::visit).map(this::asStmt).toList();
            elseBlock = new BlockStmt(elseStmt);
        }

        return new IfStmt(cond, thanBlock, elseBlock);
    }

    @Override
    public Stmt visitTimesStmt(LispyParser.TimesStmtContext ctx) {
        Expr cond = asExpr(visit(ctx.eform()));

        String ID = ctx.ID().toString();

        List<Stmt> stmts = ctx.sform().stream().map(this::visit).map(this::asStmt).toList();
        BlockStmt block = new BlockStmt(stmts);

        return new TimesStmt(cond, ID, block);
    }

}
