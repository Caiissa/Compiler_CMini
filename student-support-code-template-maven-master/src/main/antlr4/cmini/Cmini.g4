grammar Cmini;

cvar        : sform* EOF ;

eform       : '(' eform ')'                     #bracketExpr
            | '-' eform                         #unaryMinusExpr
            | eform '*' eform                   #mulExpr
            | eform '/' eform                   #divExpr
            | eform '+' eform                   #addExpr
            | eform '-' eform                   #subExpr
            | ID                                #varExpr
            | INT                               #numberExpr
            ;

sform       : exprStmt
            | varDecl
            | assignment
            | scopeStmt
            ;

exprStmt    : eform ';';

varDecl     : type ID ('=' eform)? ';';
assignment  : ID '=' eform ';';

scopeStmt   : '{' sform* '}' ;

type        : 'int';

INT         : [0-9]+ ;
ID          : [a-zA-Z_][a-zA-Z0-9_]* ;

COMMENT     : '//' ~[\r\n]* -> skip ;
WS          : [ \t\r\n,]+ -> skip ;
