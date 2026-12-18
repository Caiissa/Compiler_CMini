package lispy;

import Expr.Expr;
import lispy.statments.Stmt;

import java.util.IdentityHashMap;
import java.util.Map;

public class SemaInfo {
    public Scope globalScope = new Scope();
    public Env globalEnv = new Env();
    public Map<Stmt, Scope> symbols = new IdentityHashMap<>();
    public Map<Expr, Resolution> decls = new IdentityHashMap<>();
}


