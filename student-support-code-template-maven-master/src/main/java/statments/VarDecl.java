package statments;

import Expr.Expr;
import type.Type;

import java.util.Optional;

public record VarDecl(String name, Type type, Optional<Expr> init) implements Stmt {
    public VarDecl(String name, Type type) {
        this(name, type, Optional.empty());
    }
    public VarDecl(String name, Type type, Expr init) {
        this(name, type, Optional.of(init));
    }
}
