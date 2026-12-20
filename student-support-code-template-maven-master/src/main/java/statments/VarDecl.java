package statments;

import Expr.Expr;
import type.Type;

import java.util.Optional;

public record VarDecl(String name, Type type, Optional<Expr> init) implements Stmt {}
