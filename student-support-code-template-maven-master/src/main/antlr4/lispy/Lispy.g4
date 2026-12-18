grammar Lispy;

lvar        : sform* EOF ;

sform       : exprStmt | varDecl | letStmt ;

eform       : atom                              #atomExpr
            | ID                                #id
            | '(' '-' eform ')'                 #unaryMinusExpr
            | '(' '+' eform eform+ ')'          #addExpr
            | '(' '-' eform eform+ ')'          #subExpr
            | '(' '*' eform eform+ ')'          #mulExpr
            | '(' '/' eform eform+ ')'          #divExpr
            ;

exprStmt    : eform ;
varDecl     : '(' 'def' ID ':' type eform? ')' ;
letStmt     : '(' 'let' '(' ltBdg* ')' sform+ ')' ;

ltBdg       : '(' ID ':' type eform? ')' ;

type        : 'int';

atom        : INT ;

INT         : [0-9]+ ;

ID          : [a-zA-Z][a-zA-Z_0-9]*;

COMMENT     : ';;' ~[\r\n]* -> skip ;
WS          : [ \t\r\n,]+ -> skip ;
