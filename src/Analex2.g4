lexer grammar Analex2;

PROGRAM: 'PROGRAM';
VARIABLES: 'VARIABLES';
CONSTRAINTS: 'CONSTRAINTS';
RULES: 'RULES';
PROCESS: 'PROCESS';
IF: 'if';
THEN: 'then';
CHECK: 'check';
WAIT: 'wait';
NOT: 'not';
AND: 'and';
OR: 'or';
IMPLIES: 'implies';

ASSIGN: '=';
COLON: ':';
SEMICOLON: ';';
COMMA: ',';
OPENPAREN: '(';
CLOSEPAREN: ')';
OPENBRACKET: '{';
CLOSEBRACKET: '}';

EQUAL: '==';
DISTINCT: '!=';
GREATERTHAN: '>';
LESSTHAN: '<';

IDENT: [a-zA-Z_][a-zA-Z_0-9]*;
NUMBER: [0-9]+;
WS: [ \t\r\n]+ -> skip;
COMMENT: '//' ~[\r\n]* -> skip;
