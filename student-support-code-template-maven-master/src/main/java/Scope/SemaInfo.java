package Scope;

import Expr.Expr;
import statments.Stmt;
import type.Type;

import java.util.IdentityHashMap;
import java.util.Map;

public class SemaInfo {
    public Scope globalScope = new Scope();
    public Env globalEnv = new Env();
    public Map<Stmt, Scope> symbols = new IdentityHashMap<>();
    public Map<Expr, Resolution> decls = new IdentityHashMap<>();
    public Map<Expr, Type> types = new IdentityHashMap<>();
}


