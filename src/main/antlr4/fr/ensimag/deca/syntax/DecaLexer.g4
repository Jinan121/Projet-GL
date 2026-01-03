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


// Identificateurs
fragment LETTRE: 'a' .. 'z' | 'A' .. 'Z';
fragment DIGIT: '0' | POSITIVE_DIGIT;
IDENT: ('LETTRE' | '$' | '_') ('LETTRE' | '$' | '_' | DIGIT)* {getText(); };

// Sympboles spéciaux
PLUS: '+';
MINUS: '-';
TIMES: '*';
SLASH: '/';
PERCENT: '%';
EXCLAM: '!';
COMMA: ',';
DOT: '.';
SEMI: ';';
EQUALS: '=';
EQEQ: '==';
NEQ: '!=';
GEQ: '>=';
LEQ: '<=';
GT: '>';
LT: '<';
OR: '||';
AND: '&&';
OPARENT: '(';
CPARENT: ')';
OBRACE: '{';
CBRACE: '}';

// Littéraux entiers
fragment POSITIVE_DIGIT: '1' .. '9';
INT: '0' | POSITIVE_DIGIT DIGIT*;

// Littéraux flottants
fragment NUM: DIGIT+;
fragment SIGN: (PLUS | MINUS)?;
fragment EXP: ('E' | 'e') SIGN NUM;
fragment DEC: NUM DOT NUM;
fragment FLOATDEC: (DEC | (DEC EXP)) ('F' | 'f')?;
fragment DIGITHEX: DIGIT | ('a' .. 'f') | ('A' .. 'F');
fragment NUMHEX: DIGITHEX+;
fragment FLOATHEX: ('0x' | '0X') NUMHEX '.' NUMHEX ('P' | 'p') SIGN NUM ('F' | 'f')?;
FLOAT: FLOATDEC | FLOATHEX;

// Chaînes de caractères
fragment STRING_CAR: ~ ('"' | '\\');
STRING: '"' (STRING_CAR | '\\"' | '\\\\')* '"';
MULTI_LINE_STRING: '"' (STRING_CAR | EOL | '\\"' | '\\\\')* '"';
fragment EOL: '\r'? '\n';

// Inclusion de fichier
fragment FILENAME: (LETTRE | DIGIT | DOT | MINUS | '_');
INCLUDE: '#include' SPACE* '"' FILENAME '"';

// Commentaires
COMMENT : '/*' .*? '*/' | '//' .*? EOL { skip(); } ;
fragment SPACE: ' ';

// Mots de code
PRINT: 'print';
PRINTLN: 'println';
PRINTX: 'printx';
PRINTLNX: 'printlnx';
WHILE: 'while';
RETURN: 'return';
IF: 'if';
ELSE: 'else';
ELSEIF: 'elseif';
INSTANCEOF: 'instanceof';
READINT: 'readInt';
READFLOAT: 'readFloat';
NEW: 'new';
TRUE: 'true';
FALSE: 'false';
NULL: 'null';
THIS: 'this';
CLASS: 'class';
EXTENDS: 'extends';
PROTECTED: 'protected';
ASM: 'asm';

