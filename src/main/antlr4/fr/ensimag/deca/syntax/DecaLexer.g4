lexer grammar DecaLexer;

options {
   language=Java;
   // Tell ANTLR to make the generated lexer class extend the
   // the named class, which is where any supporting code and
   // variables will be placed.
   superClass = AbstractDecaLexer;
}

@members {
}

// Deca lexer rules.

PLUS: '+';
MINUS: '-';
TIMES: '*';
DIV: '/';
VIRGULE: ',';
POINT: '.';
SET: '=';
EQUALS: '==':
NOT_EQUALS: '!=';
BIGGER_OR_EQUALS: '>=';
SMALLER_OR_EQUALS: '<=';
SMALLER: '<';
BIGGER: '>';
OR: '||';
AND: '&&';



OPARENT: '(';
CPARENT: ')';


INDENT: ('LETTRE' | '$' | '_') ('LETTRE' | '$' | '_' | DIGIT)*
SIGN: PLUS | MINUS | '';
EXP: ('E' | 'e') SIGN NUM;
DEC: NUM POINT NUM;
FLOATDEC: (DEC | (DEC EXP)) ('F' | 'f' | '')

DIGITHEX: DIGIT | ('a' .. 'f') | ('A' .. 'F');
NUMHEX: DIGITHEX+;


// All number
DIGIT: '0' | POSITIVE_DIGIT;
POSITIVE_DIGIT: '1' .. '9';
INT: '0' | POSITIVE_DIGIT DIGIT*;
NUM: DIGIT+


//All lettre
MINUSCULE_LETTRE: 'a' .. 'z';
MAJUSCULE_LETTRE: 'A' .. 'Z';
LETTRE: MINUSCULE_LETTRE | MAJUSCULE_LETTRE;

