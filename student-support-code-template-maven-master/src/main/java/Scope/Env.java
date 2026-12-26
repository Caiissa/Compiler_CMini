package Scope;

import Value.Value;

import java.util.HashMap;
import java.util.Map;

public record Env(Env parent, Map<String, Value> values) {
    public Env() { this(null); }
    public Env(Env parent) { this(parent, new HashMap<>()); }

    // === basic functions ===
    public void define(String name, Value value) {
        values.put(name, value);
    }

    // === C exclusive ===
    public void assign(String name, int depth, Value value) {
        envAtDepth(depth).values.put(name, value);
    }

    public Value get(String name, int depth) {
        Env env = envAtDepth(depth);
        return env.values.get(name);
    }

    // === helper ===
    private Env envAtDepth(int depth) {
        return (depth == 0) ? this : parent.envAtDepth(depth - 1);
    }
}
