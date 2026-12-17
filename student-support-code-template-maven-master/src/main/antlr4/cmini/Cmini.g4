grammar Cmini;

cexpr       : eform EOF ;

eform       : '(' eform ')'                     #bracketExpr
            | '-' eform                         #unaryMinusExpr
            | eform '*' eform                   #mulExpr
            | eform '/' eform                   #divExpr
            | eform '+' eform                   #addExpr
            | eform '-' eform                   #subExpr
            | atom                              #atomExpr
            ;

atom        : INT ;

INT         : [0-9]+ ;

COMMENT     : '//' ~[\r\n]* -> skip ;
WS          : [ \t\r\n,]+ -> skip ;
