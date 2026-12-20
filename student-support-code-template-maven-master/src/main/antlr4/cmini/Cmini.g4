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
            | scopeStmt
            ;

exprStmt    : eform ;

varDecl     : type binding;

scopeStmt   : '{'  varDecl* sform+ '}' ;

binding     :  ID ('=' eform)? ';';

type        : 'int';

INT         : [0-9]+ ;

COMMENT     : '//' ~[\r\n]* -> skip ;
WS          : [ \t\r\n,]+ -> skip ;
