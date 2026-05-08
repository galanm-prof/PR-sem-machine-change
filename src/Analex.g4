lexer grammar Analex;

// Keywords
PROGRAM: 'PROGRAM';
VARIABLES: 'VARIABLES';
CONSTRAINTS: 'CONSTRAINTS';
RULES: 'RULES';
PROCESS: 'PROCESS';
CHECK: 'check';
WAIT: 'wait';
THEN: 'then';
IF: 'if';
IMPLIES: 'implies';
AND: 'and';
OR: 'or';
NOT: 'not';
TRUE: 'true';
FALSE: 'false';

// Identifiers
IDENT: [a-z_] [a-z_0-9]*;

// Literals
NUMBER: [0-9]+;

// Symbols
EQUAL:'==';
DISTINCT:'!=';
GREATERTHAN:'>';
LESSTHAN:'<';
ASSIGN: '=';
SEMICOLON: ';';
COLON: ':';
COMMA: ',';
OPENPAREN: '(';
CLOSEPAREN: ')';
OPENBRACKET: '{';
CLOSEBRACKET: '}';

// Comments
COMMENT: '//' ~[\r\n]* -> skip;

// Whitespace
WS: [ \t\r\n]+ -> skip;