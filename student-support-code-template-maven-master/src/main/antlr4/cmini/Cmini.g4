grammar Cmini;

cexpr       : eform EOF ;

eform       : eform '*' eform                   #mulExpr
            | eform '/' eform                   #divExpr
            | eform '+' eform                   #addExpr
            | eform '-' eform                   #subExpr
            | '-' eform                         #unaryMinusExpr
            | atom                              #atomExpr
            | '(' eform ')'                     #bracketExpr
            ;

atom        : INT ;

INT         : [0-9]+ ;

COMMENT     : ';;' ~[\r\n]* -> skip ;
WS          : [ \t\r\n,]+ -> skip ;
