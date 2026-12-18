package lispy.statments;

import Expr.Expr;
import lispy.type.Type;

import java.util.Optional;

public record VarDecl(String name, Type type, Optional<Expr> init) implements Stmt {}
