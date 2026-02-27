grammar Tormentor;

start: statement* EOF;

statement
    : declaration ';'
    | initialization ';'
    | printStatement ';'
    | readStatement ';'
    | usingStatement ';'
    | incrementExpr ';'
    | incrementStatement ';'
    | ifStatement
    | forStatement
    | whileStatement
    | decrementExpr ';'
    | decrementStatement ';'
    | functionDeclaration
    | arrayInitialization ';'
    | arrayAccess ';'
    | arrayDeclaration ';'
    | returnStmt ';'
    | block
    | readStatement ';'
    | functionCall ';'
    | expr ';'
    ;

usingStatement
    : USING STRING_LITERAL
    ;

functionDeclaration
    : (returnType = type) IDENTIFIER LEFT_PAREN arguments RIGHT_PAREN (body = block | ';')
    ;

type
    : VAR #VarType
    | INT #IntType
    | FLOAT #FloatType
    | DOUBLE #DoubleType
    | BOOL #BoolType
    | STRING #StringType
    | VOID #VoidType
    | ARRAY '[' type ']' #ArrayType
    ;

argument
    : type IDENTIFIER
    ;

arguments
    : (argument (COMMA argument)*)?
    ;

block
    : LCURLY (statement)* RCURLY
    ;

returnStmt
    : RETURN expr?
    ;

functionCall
    : IDENTIFIER LEFT_PAREN (expr (COMMA expr)*)? RIGHT_PAREN
    ;

ifStatement
    : IF LEFT_PAREN expr RIGHT_PAREN block
      (ELSE block)?
    ;

//ifStatement
//    : (IF LEFT_PAREN expr RIGHT_PAREN LCURLY statement* RCURLY
//      (ELSEIF LEFT_PAREN expr RIGHT_PAREN LCURLY statement* RCURLY)*)
//      (ELSE LCURLY statement* RCURLY)?
//    ;

forStatement
    : FOR LEFT_PAREN (declaration ';' expr ';' incrementExpr) RIGHT_PAREN LCURLY (statement)* RCURLY
    | FOR LEFT_PAREN (declaration ';' expr ';' incrementStatement) RIGHT_PAREN LCURLY (statement)* RCURLY
    | FOR LEFT_PAREN (declaration ';' expr ';' decrementExpr) RIGHT_PAREN LCURLY (statement)* RCURLY
    | FOR LEFT_PAREN (declaration ';' expr ';' decrementStatement) RIGHT_PAREN LCURLY (statement)* RCURLY
    ;

whileStatement
    : WHILE LEFT_PAREN expr RIGHT_PAREN LCURLY (statement)* RCURLY
    ;

declaration
    : type IDENTIFIER EQUAL expr
    | type IDENTIFIER
    ;

initialization
    : IDENTIFIER EQUAL expr
    | IDENTIFIER EQUAL functionCall
    | IDENTIFIER EQUAL arrayAccess
    ;

incrementExpr
    : IDENTIFIER '++'
    ;

incrementStatement
    : IDENTIFIER '+=' IDENTIFIER
    | IDENTIFIER '+=' expr
    ;

decrementExpr
    : IDENTIFIER '--'
    ;

decrementStatement
    : IDENTIFIER '-=' IDENTIFIER
    | IDENTIFIER '-=' expr
    ;

printStatement
    : PRINT LEFT_PAREN expr (COMMA expr)* RIGHT_PAREN // Print statement
    ;

readStatement
    : READ LEFT_PAREN STRING_LITERAL COMMA (IDENTIFIER (COMMA IDENTIFIER)*) RIGHT_PAREN
    ;

arrayDeclaration
    : type IDENTIFIER '[' expr ']'
    | type IDENTIFIER '[' expr ']' EQUAL '['(expr (COMMA expr)*)?']'
    ;

arrayInitialization
    : IDENTIFIER '[' expr ']' EQUAL expr
    | IDENTIFIER '[' expr ']' EQUAL '['(expr (COMMA expr)*)?']'
    ;

arrayAccess
    : IDENTIFIER '[' expr ']'
    ;

expr: orExpr;

orExpr
    : andExpr ((LOG_OR | OR) andExpr)*
    ;

andExpr
    : notExpr ((LOG_AND | AND) notExpr)*
    ;

notExpr
    : LOG_NOT notExpr
    | NOT notExpr
    | comparisonExpr
    ;


comparisonExpr
    : additionExpr ((GREATER_EQUAL | VECTOR_CLOSE | LESS_EQUAL | VECTOR_OPEN | EQUAL_EQUAL | NOT_EQUALS) additionExpr)*
    ;

additionExpr
    : initial=multiplicationExpr (op+=(PLUS | PLUSMULTIPLE | MINUS | MINUSMULTIPLE | INCREMENT | DECREMENT) rest+=multiplicationExpr)*;

multiplicationExpr
    : initial=exponentExpr (op+=(STAR | STARMULTIPLE | SLASH | SLASHMULTIPLE) rest+=exponentExpr)* ;

exponentExpr
    : lhs=atom (CARET rhs=exponentExpr)? ;

atom
    : NUMBER #NumberConstant
    | IDENTIFIER #VariableReference
    | FALSE #FalseVal
    | TRUE #TrueVal
    | LEFT_PAREN expr RIGHT_PAREN #GroupingOperator
    | LEFTBRACKET expr RIGHTBRACKET #ArrayPart
    | STRING_LITERAL #StringLit
    | functionCall #FuncCall
    | arrayAccess #ArrayVarAccess
    | vectorLiteral #VectorConstructor
    ;

vectorLiteral
    : VECTOR_OPEN (expr (COMMA expr)*)? VECTOR_CLOSE
    ;

fragment DIGIT: [0-9];

LEFT_PAREN: '(';
RIGHT_PAREN: ')';

LCURLY: '{' ;
RCURLY: '}' ;

LEFTBRACKET: '[';
RIGHTBRACKET: ']';

CARET: '^';
STAR: '*';
STARMULTIPLE: '*=';
SLASH: '/';
SLASHMULTIPLE: '/=';
PLUS: '+';
PLUSMULTIPLE: '+=';
MINUS: '-';
MINUSMULTIPLE: '-=';
INCREMENT: '++';
DECREMENT: '--';

VECTOR_OPEN: '<';
VECTOR_CLOSE: '>';
COMMA: ',';
EQUAL: '=';

GREATER_EQUAL: '>=';
LESS_EQUAL: '<=';
EQUAL_EQUAL: '==';
AND: 'and';
LOG_AND: '&&';
OR: 'or';
LOG_OR: '||';
NOT: 'not';
LOG_NOT: '!';
NOT_EQUALS: '!=';

FALSE: 'false';
TRUE: 'true';
STRING_LITERAL
    : '"' ( '\\' (["\\/bfnrt] | 'u' [0-9a-fA-F]) | ~["\\\r\n] )* '"';

USING: 'using';

IF: 'if';
ELSEIF: 'else if';
ELSE: 'else';

FOR: 'for';
WHILE: 'while';

VAR: 'var';
INT: 'int';
FLOAT: 'float';
DOUBLE: 'double';
STRING: 'string';
CHAR: 'char';
BOOL: 'bool';
VOID: 'void';
ARRAY: 'array';

PRINT: 'print';
READ: 'read';

RETURN: 'return';

NUMBER: ('-')? DIGIT+ ('.' DIGIT+)?;

IDENTIFIER: [a-zA-Z_] [a-zA-Z_0-9]*;

SPACES: [ \u000B\t\r\n\p{White_Space}] -> skip;
COMMENT: '/*' .*? '*/' -> skip;
LINE_COMMENT: '//' ~[\r\n]* -> skip;