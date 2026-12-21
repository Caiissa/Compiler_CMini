grammar Lispy;

lif         : sform* EOF ;
lvar        : sform* EOF ;

eform       : '(' '*' eform eform+ ')'   #mulExpr
            | '(' '/' eform eform+ ')'   #divExpr
            | '(' '+' eform eform+ ')'   #addExpr
            | '(' '-' eform eform+ ')'   #subExpr
            | '(' '-' eform ')'          #unMinusExpr
            | '(' '<' eform eform ')'    #lessThanExpr
            | '(' '>' eform eform ')'    #greaterThanExpr
            | '(' '==' eform eform ')'   #equalsExpr
            | '(' '!=' eform eform ')'   #notEqualsExpr
            | ID                         #varExpr
            | INT                        #numberExpr
            | BOOL                       #boolLit
            ;

sform       : exprStmt
            | varDecl
            | letStmt
            | ifStmt
            | timesStmt
            ;

exprStmt    : eform ;

varDecl     : '(' 'def' binding ')' ;

letStmt     : '(' 'let' '(' letBinding* ')' sform+ ')' ;
letBinding  : '(' binding ')' ;

binding     :  ID ':' type eform? ;

ifStmt      : '(' 'if' eform thenBranch elseBranch? ')' ;
thenBranch  : sform+ ;
elseBranch  : '(' 'else' sform+ ')' ;

timesStmt   : '(' 'times' eform '(' ID ')' sform+ ')' ;

type        : 'int'
            | 'bool'
            ;

INT         : [0-9]+ ;
BOOL        : 'true' | 'false' ;
ID          : [a-zA-Z][a-zA-Z0-9]* ;

COMMENT     : ';;' ~[\r\n]* -> skip ;
WS          : [ \t\n\r] -> skip ;
