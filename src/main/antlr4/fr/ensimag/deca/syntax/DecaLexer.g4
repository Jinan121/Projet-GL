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





ASM :   'asm'   ;
CLASS:   'class'  ;
EXTENDS: 'extends'   ;
ELSE:    'else'   ;
FALSE:   'false'  ;
IF:      'if'     ;
INSTANCEOF: 'instanceof' ;
NEW:     'new'    ;
NULL:    'null'   ;
READINT:    'readInt'   ;
READFLOAT:  'readFloat' ;
PRINT :  'print' ;
PRINTLN: 'println' ;
PRINTX : 'printx' ;
PRINTLNX : 'printlnx'  ;
PROTECTED:  'protected' ;
RETURN:     'return'    ;
THIS:       'this'      ;
TRUE:       'true'      ;
WHILE:      'while'     ;


OBRACE : '{';
CBRACE: '}';
SEMI : ';' ;
OPARENT : '(' ;
CPARENT : ')' ;
COMMA : ',';
DOT: '.';
EQUALS : '=';


OR:'||';
AND:'&&';
EQEQ :'==';
NEQ : '!=' ;
LEQ :'<=' ;
GEQ : '>=' ;
GT : '>' ;
LT :'<' ;
PLUS :'+';
MINUS : '-' ;
TIMES : '*' ;
SLASH : '/' ;
PERCENT : '%' ;
EXCLAM : '!' ;




fragment DIGIT : ('0'..'9') ;
fragment LETTER : ('a'..'z'
                  |'A'..'Z'
                  )
                  ;

IDENT : (LETTER | '$' | '_')(LETTER | DIGIT | '$' | '_')* ;

fragment POSITIVE_DIGIT : ('1'..'9') ;
INT  : '0' | POSITIVE_DIGIT DIGIT*;
NUM : DIGIT+ ;
SIGN : '+' | '-' ;
fragment DEC : NUM '.' NUM ;
fragment EXP : ('E' | 'e') SIGN? NUM ;
fragment FLOATDEC : (DEC EXP?) ('F'|'f')?  ;
fragment DIGITHEX : ('0'..'9'
                  |'A'..'F'
                  |'a'..'f'
                  )
                  ;
fragment NUMHEX : DIGITHEX+ ;
fragment FLOATHEX : ('0x' | '0X') NUMHEX '.' NUMHEX ('P' | 'p') SIGN? NUM ('F' |'f')? ;
FLOAT : FLOATDEC | FLOATHEX ;



EOL : [\n\r]+ -> skip ;

fragment STRING_CAR : ~(
                     '"'
                     |'\\'
                     |'\r'
                     |'\n'
                     )
                     ;
STRING : '"' (STRING_CAR | '\\"' | '\\\\')* '"' ;
MULTI_LINE_STRING : '"' (STRING_CAR | '\r'| '\n' | '\\"' | '\\\\')* '"' ;




LINE_COMMENT : '//'~('\n'| '\r' )* -> skip ;
STAND_COMMENT : '/*' .*? '*/' -> skip ;


TS : [ \t]+ -> skip ;
fragment FILENAME : (LETTER | DIGIT | '.' | '-' | '_')+ ;
INCLUDE :'#include' (' ')* '"' FILENAME '"' ;


