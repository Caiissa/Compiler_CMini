grammar Cmini;

cif         : sform* EOF ;
cvar        : sform* EOF ;

eform       : '(' eform ')'                     #bracketExpr
            | '-' eform                         #unaryMinusExpr
            | eform '*' eform                   #mulExpr
            | eform '/' eform                   #divExpr
            | eform '+' eform                   #addExpr
            | eform '-' eform                   #subExpr
            | eform '<' eform                   #lessThanExpr
            | eform '>' eform                   #greaterThanExpr
            | eform '==' eform                  #equalsExpr
            | eform '!=' eform                  #notEqualsExpr
            | INT                               #numberExpr
            | BOOL                              #boolLit
            | ID                                #varExpr
            ;

sform       : exprStmt
            | varDecl
            | assignment
            | scopeStmt
            | ifStmt
            | forStmt
            | whileStmt
            ;

exprStmt    : eform ';';

varDecl     : type ID ('=' eform)? ';';
assignment  : ID '=' eform ';';

scopeStmt   : '{' sform* '}' ;

ifStmt      : 'if' '(' eform ')' thenBranch elseBranch? ;
thenBranch  : '{' sform+ '}';
elseBranch  : 'else' '{' sform+ '}' ;

forStmt     : 'for' '(' varDecl ';' eform ';' assignment ')' '{' sform+ '}';

whileStmt   : 'while' '(' eform ')' '{' sform+ '}';

type        : 'int'
            | 'bool'
            ;

INT         : [0-9]+ ;
BOOL        : 'true' | 'false' ;
ID          : [a-zA-Z][a-zA-Z0-9]* ;

COMMENT     : '//' ~[\r\n]* -> skip ;
WS          : [ \t\r\n,]+ -> skip ;
