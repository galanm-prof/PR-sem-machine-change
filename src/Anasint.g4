parser grammar Anasint;
options{
   tokenVocab=Analex;
}
program : PROGRAM IDENT variables constraints rules process EOF;
variables : VARIABLES decl_vars SEMICOLON;
decl_var : IDENT COLON type;
decl_vars : decl_var
          | decl_var COMMA decl_vars
          ;
type: OPENBRACKET (values)? CLOSEBRACKET;
values: numberValues | symbolValues;
numberValues: NUMBER (COMMA numberValues)? ;
symbolValues: IDENT (COMMA symbolValues)? ;
constraints : CONSTRAINTS (constraint)*;
constraint : NUMBER COLON formula IMPLIES formula SEMICOLON;
rules: RULES (rl)*;
rl: IF formula THEN actions SEMICOLON;
term: NUMBER | IDENT;
relation: term EQUAL term
   | term DISTINCT term
   | term GREATERTHAN term
   | term LESSTHAN term
   ;
formula: relation
   | NOT formula
   | formula AND formula
   | formula OR formula
   | OPENPAREN formula CLOSEPAREN
   ;
process: PROCESS (location)*;
location: NUMBER COLON instructions;
instructions: assignments+
            | check
            | waiting;
assignment: IDENT ASSIGN term SEMICOLON;
actions: OPENBRACKET assignments CLOSEBRACKET;
assignments: assignment (assignments)?;
check: CHECK OPENPAREN constraint_refs CLOSEPAREN SEMICOLON;
constraint_refs: OPENBRACKET numbers CLOSEBRACKET;
numbers: NUMBER (COMMA numbers)?;
waiting: WAIT OPENPAREN formula CLOSEPAREN SEMICOLON;

