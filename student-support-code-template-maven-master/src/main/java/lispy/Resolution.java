package lispy;

import lispy.statments.Stmt;

public record Resolution(Stmt decl, int depth) {}
