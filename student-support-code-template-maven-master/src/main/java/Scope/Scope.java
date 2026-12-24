package Scope;

import statments.Stmt;

import java.util.HashMap;
import java.util.Map;

public record Scope(Scope parent, Map<String, Stmt> symbols) {

    public Scope() {this(null); }
    public Scope(Scope enclosing) { this(enclosing , new HashMap<>()); }

    public void bind(String name, Stmt symbol) {
        if (symbols.containsKey(name)) throw new RuntimeException("name already defined [Scope]");
        symbols.put(name, symbol);
    }

    // C exklusiv
    public void assign(String name, Stmt symbol){
        if(!symbols.containsKey(name)) throw new RuntimeException("name is not defined [Scope]");
        symbols.replace(name, symbol);
    }

    public Resolution resolve(String name) { return resolve(name, 0); }

    private Resolution resolve(String name, int depth) {
        if (symbols.containsKey(name)) return new Resolution(symbols.get(name), depth);
        if (parent != null) return parent.resolve(name, depth + 1);
        throw new RuntimeException("undefined name [Scope]");
    }
}
