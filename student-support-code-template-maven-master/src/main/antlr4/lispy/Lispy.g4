grammar Lispy;

lvar        : sform* EOF ;

eform       : '(' '*' eform eform+ ')'   #mulExpr
            | '(' '/' eform eform+ ')'   #divExpr
            | '(' '+' eform eform+ ')'   #addExpr
            | '(' '-' eform eform+ ')'   #subExpr
            | '(' '-' eform ')'          #unMinusExpr
            | ID                         #varExpr
            | INT                        #numberExpr
            ;

sform       : exprStmt
            | varDecl
            | letStmt
            ;

exprStmt    : eform ;

varDecl     : '(' 'def' binding ')' ;

letStmt     : '(' 'let' '(' letBinding* ')' sform+ ')' ;
letBinding  : '(' binding ')' ;

binding     :  ID ':' type eform? ;

type        : 'int';

INT         : [0-9]+ ;
ID          : [a-zA-Z][a-zA-Z0-9]* ;

COMMENT     : ';;' ~[\r\n]* -> skip ;
WS          : [ \t\n\r] -> skip ;
