package rs.raf.tormentor.ast;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.AbstractParseTreeVisitor;
import org.antlr.v4.runtime.tree.TerminalNode;
import rs.raf.tormentor.Tormentor;
import tormentor.parser.TormentorLexer;
import tormentor.parser.TormentorParser;
import tormentor.parser.TormentorParser.*;
import tormentor.parser.TormentorVisitor;

import java.util.*;
import java.util.stream.Collectors;


public class CSTtoASTConverter extends AbstractParseTreeVisitor<Tree> implements TormentorVisitor<Tree> {
    private final Tormentor tormentor;

    public CSTtoASTConverter(Tormentor tormentor) {
        this.tormentor = tormentor;
        openBlock();
    }

    @Override
    public Tree visitStart(StartContext ctx) {
        var loc = getLocation(ctx);
        var stmts = ctx.statement()
                /* Take all the parsed statements, ... */
                .stream()
                /* ... visit them using this visitor, ... */
                .map(this::visit)
                /* ... then cast them to statements (because 'start: statement*',
                   so they can't be anything else), ...  */
                .map(x -> (Statement) x)
                /* ... and put them into a list.  */
                .toList();
        return new StatementList(loc, stmts);
    }

    private final List<Map<String, Declaration>> environments = new ArrayList<>();

    /** Open a new scope. */
    private void openBlock() {
        environments.add(new HashMap<>());
    }
    /** Removes the last scope. */
    private void closeBlock() {
        environments.removeLast();
    }

    /** Saves a declaration into the current environment, diagnosing
     redeclaration. */
    private void pushDecl(String name, Declaration decl) {
        Map<String, Declaration> currentEnvironment = environments.getLast();

        if (currentEnvironment.containsKey(name)) {
            tormentor.error(decl.getLocation(), "Variable %s already declared".formatted(name));
        }

        environments.getLast().put(name, decl);
    }

    private void popDecl(Declaration decl) {
        Map<String, Declaration> currentEnvironment = environments.getLast();
        currentEnvironment.remove(decl.getName());
    }

    /** Tries to find a declaration in any scope parent to this one.  */
    private Optional<Declaration> findVariable(Location loc, String name) {
        /* Walk through the scope, starting at the top one, ... */
        for (var block : environments.reversed()) {
            /* ... for each of them, try to find the name we're looking for in
               the environment... */
            var decl = block.get(name);

            if (decl != null) {
                /* ... and if it is found, return it....  */
                return Optional.of(decl);
            }
        }
        /* ... otherwise, we fell through and found nothing.  Diagnose and
           continue.  */
        tormentor.error(loc, "Failed to find variable '%s' in current scope", name);
        return Optional.empty();
    }

    private Type convertType(TypeContext ctx) {
        return switch (ctx) {
            case ArrayTypeContext arr ->
                    tormentor.listOfType(convertType(arr.type()));
            case VarTypeContext ignored -> tormentor.getVarType();
            case IntTypeContext ignored -> tormentor.getIntType();
            case FloatTypeContext ignored -> tormentor.getFloatType();
            case DoubleTypeContext ignored -> tormentor.getDoubleType();
            case BoolTypeContext ignored -> tormentor.getBoolType();
            case StringTypeContext ignored -> tormentor.getStringType();
            case VoidTypeContext ignored -> tormentor.getVoidType();
            default -> throw new AssertionError("forgot a case");
        };
    }

    @Override
    public Tree visitStatement(StatementContext ctx) {
        /* A statement just contains a child.  Visit it instead.  It has to be
           a statement, so we check for that by casting.

           Note that we assume here that statement is defined as an OR of many
           different rules, with its first child being whatever the statement
           actually is, and the rest, if any, are unimportant.  */
        var subStatement = visit(ctx.getChild(0));
        if (subStatement instanceof Expr e) {
            /* It's an expression statement.  */
            subStatement = new ExprStmt(e.getLocation(), e);
        }
        return subStatement;
    }

    @Override
    public Tree visitUsingStatement(UsingStatementContext ctx) {
        var libraryName = ctx.STRING_LITERAL().getText();
        var loc = getLocation(ctx);
        return new UsingStmt(loc, libraryName);
    }

    @Override
    public Tree visitFunctionDeclaration(FunctionDeclarationContext ctx) {
        var name = ctx.IDENTIFIER().getText();
        var declLoc = getLocation(ctx.start).span(getLocation(ctx.returnType.start));

        var funDecl = new FunctionDecl(declLoc, null, name, null, convertType(ctx.returnType));

        openBlock();

        var args = (Arguments) visitArguments(ctx.arguments());
        var body = (StatementList) visit(ctx.body);

        closeBlock();

        funDecl.setArgs(args);
        funDecl.setBody(body);

        pushDecl(name, funDecl);

        findVariable(getLocation(ctx), name);

        return funDecl;
    }

    @Override
    public Tree visitVarType(VarTypeContext ctx) {
        return visit(ctx.VAR());
    }

    @Override
    public Tree visitIntType(IntTypeContext ctx) {
        return visit(ctx.INT());
    }

    @Override
    public Tree visitFloatType(FloatTypeContext ctx) {
        return visit(ctx.FLOAT());
    }

    @Override
    public Tree visitDoubleType(DoubleTypeContext ctx) {
        return visit(ctx.DOUBLE());
    }

    @Override
    public Tree visitBoolType(BoolTypeContext ctx) {
        return visit(ctx.BOOL());
    }

    @Override
    public Tree visitStringType(StringTypeContext ctx) {
        return visit(ctx.STRING());
    }

    @Override
    public Tree visitVoidType(VoidTypeContext ctx) {
        return visit(ctx.VOID());
    }

    @Override
    public Tree visitArrayType(ArrayTypeContext ctx) {
        return visit(ctx.ARRAY());
    }

    @Override
    public Tree visitArgument(ArgumentContext ctx) {
        var loc = getLocation(ctx);
        String identifier = ctx.IDENTIFIER().getText();
        Type type = convertType(ctx.type());
        Declaration decl = new Declaration(loc, identifier, null);
        decl.setDeclaredType(convertType(ctx.type()));
        pushDecl(identifier, decl);

        Argument argument = new Argument(loc, identifier, type);
        argument.setDeclaration(decl);

        return argument;
    }

    @Override
    public Tree visitArguments(ArgumentsContext ctx) {
        var loc = getLocation(ctx);
        var arguments = ctx.argument()
                .stream()
                .map(this::visit)
                .map(x -> (Argument) x) // Cast each visited result to an Argument
                .collect(Collectors.toCollection(ArrayList::new));

        // Create an ArgumentList node from the collected arguments
        return new Arguments(loc, arguments);
    }

    @Override
    public Tree visitBlock(BlockContext ctx) {
        var loc = getLocation(ctx);
        openBlock();

        var stmts = ctx.statement()
                /* Take all the parsed statements, ... */
                .stream()
                /* ... visit them using this visitor, ... */
                .map(this::visit)
                /* ... then cast them to statements (because 'start: statement*',
                   so they can't be anything else), ...  */
                .map(x -> (Statement) x)
                /* ... and put them into a list.  */
                .collect(Collectors.toCollection(ArrayList::new));

        /* Close the one opened above.  */
        closeBlock();
        return new StatementList(loc, stmts);
    }

    @Override
    public Tree visitReturnStmt(ReturnStmtContext ctx) {
        var value = (Expr) visit(ctx.expr());
        var loc = getLocation(ctx);
        return new ReturnStmt(loc, value);
    }

    private Expr makeIdentifierRef(TerminalNode identifier) {
        assert identifier.getSymbol().getType() == TormentorParser.IDENTIFIER;
        var loc = getLocation(identifier);
        return findVariable(loc, identifier.getText())
                /* ... and if you do find it, make it into an expression, ... */
                .map(decl -> (Expr) new VarRef(loc, decl))
                /* ... and if you fail, make it an error expression.  */
                .orElseGet(() -> new ErrorExpr(loc));
    }

    @Override
    public Tree visitFunctionCall(FunctionCallContext ctx) {
        var loc = getLocation(ctx);
        var function = ctx.IDENTIFIER();
        var functionName = function.getText();
        var args = ctx.expr().stream().map(this::visit).map(x -> (Expr) x).collect(Collectors.toList());

        var funcDecl = findVariable(loc, functionName);

        Declaration decl;
        FunctionCall functionCall = null;

        if (funcDecl.isPresent()) {
            decl = funcDecl.get();
            functionCall = new FunctionCall(loc, makeIdentifierRef(function), functionName, args);
            functionCall.setResultType(decl.getDeclaredType());
        }

        return functionCall;
    }

    @Override
    public Tree visitIfStatement(IfStatementContext ctx) {
        var loc = getLocation(ctx);
        var condition = (Expr) visit(ctx.expr());
        openBlock();
        var statements = ctx.block().stream().map(this::visit).map(x -> (Statement) x).toList();
        closeBlock();
        return new IfStmt(loc, condition, statements);
    }

    @Override
    public Tree visitForStatement(ForStatementContext ctx) {
        var loc = getLocation(ctx);
        var variable = (Declaration) visit(ctx.declaration());
        var expr = (Expr) visit(ctx.expr());
        openBlock();
        ForStmt returnStatement = null;
        var statements = ctx.statement().stream().map(this::visit).map(x -> (Statement) x).toList();
        if (ctx.incrementExpr() != null) {
            var incrementExpr = (Expr) visit(ctx.incrementExpr());
            returnStatement = new ForStmt(loc, variable, expr, incrementExpr, null, statements);
        }
        else if (ctx.decrementExpr() != null) {
            var decrementExpr = (Expr) visit(ctx.decrementExpr());
            returnStatement = new ForStmt(loc, variable, expr, decrementExpr, null, statements);
        }
        else if (ctx.incrementStatement() != null) {
            var incrementStmt = (Statement) visit(ctx.incrementStatement());
            returnStatement = new ForStmt(loc, variable, expr, null, incrementStmt, statements);
        }
        else if (ctx.decrementStatement() != null) {
            var decrementStmt = (Statement) visit(ctx.decrementStatement());
            returnStatement = new ForStmt(loc, variable, expr, null, decrementStmt, statements);
        }
        closeBlock();

        return returnStatement;
    }

    @Override
    public Tree visitWhileStatement(WhileStatementContext ctx) {
        var loc = getLocation(ctx);
        var condition = (Expr) visit(ctx.expr());
        openBlock();
        var statements = ctx.statement().stream().map(this::visit).map(x -> (Statement) x).toList();
        closeBlock();
        return new WhileStmt(loc, condition, statements);
    }

    @Override
    public Tree visitDeclaration(DeclarationContext ctx) {
        var loc = getLocation(ctx);
        var name = ctx.IDENTIFIER().getText();
        var value = (Expr) visit(ctx.expr());

        var declaration = new Declaration(loc, name, value);
        Type varType = convertType(ctx.type());
        declaration.setDeclaredType(varType);
        declaration.getValue().setResultType(varType);

        pushDecl(name, declaration);

        findVariable(loc, name);

        return declaration;
    }

    @Override
    public Tree visitInitialization(InitializationContext ctx) {
        var varName = ctx.IDENTIFIER().getText();
        Expr value;
        if (ctx.expr() != null) {
            value = (Expr) visit(ctx.expr());
        }
        else {
            value = (Expr) visit(ctx.functionCall());
        }
        var loc = getLocation(ctx);

        var declaration = findVariable(loc, ctx.IDENTIFIER().getText());

        Declaration de = null;
        if (declaration.isPresent()) {
            de = declaration.get();
        }

        if (de != null) {
            return new InitializationStmt(loc, de, value);
        }
        else {
            return findVariable(loc, ctx.IDENTIFIER().getText())
                    /* ... and if you do find it, make it into an expression, ... */
                    .map(decl -> (Tree) new VarRef(loc, decl))
                    /* ... and if you fail, make it an error expression.  */
                    .orElseGet(() -> new ErrorExpr(loc));
        }
    }

    @Override
    public Tree visitIncrementExpr(IncrementExprContext ctx) {
        var loc = getLocation(ctx);
        var varName = ctx.IDENTIFIER().getText();
        IncrementExpr incrementExpr;
        var declaration = findVariable(loc, varName);
        if (declaration.isPresent()) {
            Declaration de = declaration.get();
            incrementExpr = new IncrementExpr(loc, de);
            incrementExpr.setDeclaredType(de.getDeclaredType());
            return incrementExpr;
        }

        return new ErrorExpr(loc);
    }

    @Override
    public Tree visitIncrementStatement(IncrementStatementContext ctx) {
        var loc = getLocation(ctx);
        var varName = ctx.IDENTIFIER(0).getText();
        var varDeclaration = findVariable(loc, varName);
        IncrementStmt incrementStmt = null;
        var declaration = findVariable(loc, varName);
        Declaration de;

        if (declaration.isPresent()) {
            de = declaration.get();

            if (ctx.expr() != null) {
                if (varDeclaration.isPresent()) {
                    Declaration varDe = varDeclaration.get();
                    var value = (Expr) visit(ctx.expr());
                    incrementStmt = new IncrementStmt(loc, varDe, value);
                    incrementStmt.setDeclaredType(de.getDeclaredType());
                }
            }
            else {
                if (varDeclaration.isPresent()) {
                    Declaration varDe = varDeclaration.get();
                    var value = ctx.IDENTIFIER(1).getText();
                    incrementStmt = new IncrementStmt(loc, varDe, value);
                    incrementStmt.setDeclaredType(de.getDeclaredType());
                    var valueDeclaration = findVariable(loc, value);
                    if (valueDeclaration.isPresent()) {
                        var valueDecl = valueDeclaration.get();
                        incrementStmt.setDeclaredType(de.getDeclaredType());
                        incrementStmt.setValueType(valueDecl.getDeclaredType());
                    }
                }
            }

            return incrementStmt;
        }

        return new ErrorExpr(loc);
    }

    @Override
    public Tree visitDecrementExpr(DecrementExprContext ctx) {
        var loc = getLocation(ctx);
        var varName = ctx.IDENTIFIER().getText();
        DecrementExpr decrementExpr;
        var declaration = findVariable(loc, varName);
        if (declaration.isPresent()) {
            Declaration de = declaration.get();
            decrementExpr = new DecrementExpr(loc, de);
            decrementExpr.setDeclaredType(de.getDeclaredType());
            return decrementExpr;
        }

        return new ErrorExpr(loc);
    }

    @Override
    public Tree visitDecrementStatement(DecrementStatementContext ctx) {
        var loc = getLocation(ctx);
        var varName = ctx.IDENTIFIER(0).getText();
        DecrementStmt decrementStmt = null;
        var declaration = findVariable(loc, varName);
        var varDeclaration = findVariable(loc, varName);
        Declaration de;

        if (declaration.isPresent()) {
            de = declaration.get();
            if (ctx.expr() != null) {
                var value = (Expr) visit(ctx.expr());
                if (varDeclaration.isPresent()) {
                    Declaration varDec = varDeclaration.get();
                    decrementStmt = new DecrementStmt(loc, varDec, value);
                    decrementStmt.setDeclaredType(de.getDeclaredType());
                }
            }
            else {
                var value = ctx.IDENTIFIER(1).getText();
                var valueDeclaration = findVariable(loc, value);
                if (valueDeclaration.isPresent()) {
                    var valueDecl = valueDeclaration.get();
                    decrementStmt = new DecrementStmt(loc, varName, value);
                    decrementStmt.setDeclaredType(de.getDeclaredType());
                    decrementStmt.setValueType(valueDecl.getDeclaredType());
                }
            }

            return decrementStmt;
        }

        return new ErrorExpr(loc);
    }

    @Override
    public Tree visitPrintStatement(PrintStatementContext ctx) {
        var loc = getLocation(ctx);
        var args = ctx.expr()
                /* Take all the parsed arguments, ... */
                .stream()
                /* ... visit them using this visitor, ... */
                .map(this::visit)
                /* ... then cast them to expressions, ...  */
                .map(x -> (Expr) x)
                /* ... and put them into a list.  */
                .toList();
        return new PrintStmt(loc, args);
    }

    @Override
    public Tree visitReadStatement(ReadStatementContext ctx) {
        var loc = getLocation(ctx);
        String quotedTypes = ctx.STRING_LITERAL().getText();
        quotedTypes = quotedTypes.substring(1, quotedTypes.length() - 1);
        List<Type> types = Arrays.stream(quotedTypes.split(","))
                .map(String::trim)
                .map(this::convertStringToType)
                .toList();

        List<Declaration> declarations = new ArrayList<>();
        for (var identifier : ctx.IDENTIFIER()) {
            var declaration = findVariable(getLocation(identifier), identifier.getText());
            declarations.add(declaration.orElseThrow(() ->
                    new RuntimeException("Variable not declared: " + identifier.getText())));
        }

        return new ReadStmt(loc, types, declarations);
    }

    private Type convertStringToType(String typeName) {
        return switch (typeName) {
            case "int" -> tormentor.getIntType();
            case "float" -> tormentor.getFloatType();
            case "double" -> tormentor.getDoubleType();
            case "bool" -> tormentor.getBoolType();
            case "string" -> tormentor.getStringType();
            default -> throw new IllegalArgumentException("Invalid type: " + typeName);
        };
    }

    @Override
    public Tree visitArrayDeclaration(ArrayDeclarationContext ctx) {
        var varName = ctx.IDENTIFIER().getText();
        var loc = getLocation(ctx);

        var size = (Expr) visit(ctx.expr(0));

        var type = convertType(ctx.type());

        List<Expr> values = new ArrayList<>();
        for (int i = 1; i < ctx.expr().size(); i++) {
            values.add((Expr) visit(ctx.expr(i)));
        }

        Declaration arrayDeclaration = new Declaration(loc, varName, null);

        var arrayDecl = new ArrayDeclarationStmt(loc, type, arrayDeclaration, size, values);
        arrayDecl.setArraySize(Integer.parseInt(ctx.expr(0).getText()));

        pushDecl(varName, arrayDecl);

        findVariable(loc, varName);

        return arrayDecl;
    }

    @Override
    public Tree visitArrayInitialization(ArrayInitializationContext ctx) {
        var varName = ctx.IDENTIFIER().getText();
        var index = ctx.expr(0).getText();
        List<Expr> values = new ArrayList<>();
        for (int i = 1; i < ctx.expr().size(); i++) {
            values.add((Expr) visit(ctx.expr(i)));
        }

        var loc = getLocation(ctx);

        var declaration = findVariable(loc, ctx.IDENTIFIER().getText());

        Declaration de;
        if (declaration.isPresent()) {
            de = declaration.get();

            ArrayInitializationStmt arrayInitializationStmt;

            arrayInitializationStmt = new ArrayInitializationStmt(loc, de, index, values);
            arrayInitializationStmt.setDeclaredType(de.getDeclaredType());

            ArrayDeclarationStmt arrayDeclarationStmt = (ArrayDeclarationStmt) de;
            arrayDeclarationStmt.getValues().addAll(arrayInitializationStmt.getValues());

            popDecl(arrayDeclarationStmt);
            pushDecl(varName, arrayDeclarationStmt);

            return arrayInitializationStmt;
        }

        return new ErrorExpr(loc);
    }

    @Override
    public Tree visitArrayAccess(ArrayAccessContext ctx) {
        var loc = getLocation(ctx);
        var varName = ctx.IDENTIFIER().getText();
        var index = (Expr) visit(ctx.expr());
        var declaration = findVariable(loc, varName);
        if (declaration.isPresent()) {
            Declaration de = declaration.get();
            ArrayAccessExpr arrayAccessExpr;
            arrayAccessExpr = new ArrayAccessExpr(loc, de, index);
            arrayAccessExpr.setDeclaredType(de.getDeclaredType());
            int ind = Integer.parseInt(ctx.expr().getText());
            arrayAccessExpr.setArrayIndex(ind);
            return arrayAccessExpr;
        }

        return new ErrorExpr(loc);
    }

    @Override
    public Tree visitExpr(ExprContext ctx) {
        /* expr: additionExpr; so we just return that.  */
        return visit(ctx.orExpr());
    }

    @Override
    public Tree visitOrExpr(OrExprContext ctx) {
        var leftExpr = (Expr) visit(ctx.andExpr(0));
        for (int i = 1; i < ctx.andExpr().size(); i++) {
            var rightExpr = (Expr) visit(ctx.andExpr(i));
            var location = leftExpr.getLocation().span(rightExpr.getLocation());
            leftExpr = new Expr(location, Expr.Operation.OR, leftExpr, rightExpr);
        }
        return leftExpr;
    }

    @Override
    public Tree visitAndExpr(AndExprContext ctx) {
        var leftExpr = (Expr) visit(ctx.notExpr(0));
        for (int i = 1; i < ctx.notExpr().size(); i++) {
            var rightExpr = (Expr) visit(ctx.notExpr(i));
            var location = leftExpr.getLocation().span(rightExpr.getLocation());
            leftExpr = new Expr(location, Expr.Operation.AND, leftExpr, rightExpr);
        }
        return leftExpr;
    }

    @Override
    public Tree visitNotExpr(NotExprContext ctx) {
        // If the context contains a NOT or LOGICAL_NOT operator, process it as unary
        if (ctx.NOT() != null || ctx.LOG_NOT() != null) {
            var operand = (Expr) visit(ctx.notExpr()); // Recursively process the operand
            var location = operand.getLocation(); // Location of the operand
            var operation = ctx.NOT() != null ? Expr.Operation.NOT : Expr.Operation.LOGICAL_NOT;
            return new Expr(location, operation, operand);
        }

        // If no NOT/LOGICAL_NOT, delegate to the comparison expression
        return visit(ctx.comparisonExpr());
    }

    @Override
    public Tree visitComparisonExpr(ComparisonExprContext ctx) {
        var leftExpr = (Expr) visit(ctx.additionExpr(0));

        for (int i = 0; i < ctx.additionExpr().size() - 1; i++) {
            var op = ctx.getChild((i * 2) + 1).getText();  // Get the operator text
            var rightExpr = (Expr) visit(ctx.additionExpr(i + 1));

            var exprOp = switch (op) {
                case ">" -> Expr.Operation.GREATER;
                case "<" -> Expr.Operation.LESS;
                case ">=" -> Expr.Operation.GREATER_EQUAL;
                case "<=" -> Expr.Operation.LESS_EQUAL;
                case "==" -> Expr.Operation.EQUAL_TO;
                case "!=" -> Expr.Operation.NOT_EQUAL_TO;
                case "not" -> Expr.Operation.NOT;
                case "!" -> Expr.Operation.LOGICAL_NOT;
                case "&&" -> Expr.Operation.LOGICAL_AND;
                case "and" -> Expr.Operation.AND;
                case "||" -> Expr.Operation.LOGICAL_OR;
                case "or" -> Expr.Operation.OR;

                default -> throw new IllegalArgumentException("Unhandled comparison operator: " + op);
            };

            var loc = leftExpr.getLocation().span(rightExpr.getLocation());
            leftExpr = new Expr(loc, exprOp, leftExpr, rightExpr);
        }

        return leftExpr;
    }

    @Override
    public Tree visitAdditionExpr(AdditionExprContext ctx) {
        /* Now this one is annoying.  We have a rule structure of:
             e: f (op=(OP1 | OP2 | ...) f)*;

           ... so, we have many 'f's, out of which first is initial, and the
           rest are combined in accordance to op.  To make this a little
           easier, lets label the first 'f' 'initial', and the others 'rest':

             e: initial=f (op=(OP1 | OP2 | ...) f)*;

           Following that, we can iterate 'op' and 'f' using the same indices,
           and combine them.

           See
           https://github.com/antlr/antlr4/blob/dev/doc/parser-rules.md#rule-element-labels
           ... for information about labels.  */

        var value = (Expr) visit(ctx.initial);

        assert ctx.op.size() == ctx.rest.size();
        for (int i = 0; i < ctx.op.size(); i++) {
            var op = ctx.op.get(i);
            var rhs = (Expr) visit(ctx.rest.get(i));

            var exprOp = switch (op.getType()) {
                case TormentorLexer.PLUS -> Expr.Operation.ADD;
                case TormentorLexer.PLUSMULTIPLE -> Expr.Operation.ADDMULTIPLE;
                case TormentorLexer.MINUS -> Expr.Operation.SUB;
                case TormentorLexer.MINUSMULTIPLE -> Expr.Operation.SUBMULTIPLE;
                case TormentorLexer.INCREMENT -> Expr.Operation.INCREMENT;
                case TormentorLexer.DECREMENT -> Expr.Operation.DECREMENT;
                default -> throw new IllegalArgumentException("unhandled expr op " + op);
            };

            /* For an expression A+B+C, the location spanning A+B is the
               location from the start of A to the end of B, which will
               conveniently be created by
               {@code A.getLocation().span(b.getLocation())}.  */
            var loc = value.getLocation().span(rhs.getLocation());
            value = new Expr(loc, exprOp, value, rhs);
        }
        return value;
    }

    @Override
    public Tree visitMultiplicationExpr(MultiplicationExprContext ctx) {
        /* This one is even more annoying, because it's the exact same.  It is
           possible to abstract and not specify twice, but I won't do that
           here.  It's long and ugly.  */
        var value = (Expr) visit(ctx.initial);

        assert ctx.op.size() == ctx.rest.size();
        for (int i = 0; i < ctx.op.size(); i++) {
            var op = ctx.op.get(i);
            var rhs = (Expr) visit(ctx.rest.get(i));

            /* This part changed, I guess.  */
            var exprOp = switch (op.getType()) {
                case TormentorLexer.STAR -> Expr.Operation.MUL;
                case TormentorLexer.STARMULTIPLE -> Expr.Operation.MULMULTIPLE;
                case TormentorLexer.SLASH -> Expr.Operation.DIV;
                case TormentorLexer.SLASHMULTIPLE -> Expr.Operation.DIVMULTIPLE;
                default -> throw new IllegalArgumentException("unhandled expr op " + op);
            };

            var loc = value.getLocation().span(rhs.getLocation());
            value = new Expr(loc, exprOp, value, rhs);
        }
        return value;
    }

    @Override
    public Tree visitExponentExpr(ExponentExprContext ctx) {
        /* This is a right-associative operation, specified as:
             exp: term (CARET exp)?;

           ... so, it's even easier.  */
        var lhs = (Expr) visit(ctx.lhs);
        if (ctx.rhs == null)
            return lhs;

        var rhs = (Expr) visit(ctx.rhs);
        return new Expr(lhs.getLocation().span(rhs.getLocation()),
                Expr.Operation.POW, lhs, rhs);
    }

    @Override
    public Tree visitNumberConstant(NumberConstantContext ctx) {
        /* Each labeled alternative gets its own visitor, making this quite
           convenient.  */
        var loc = getLocation(ctx);
        return new NumberLit(loc, Double.parseDouble(ctx.getText()));
    }

    @Override
    public Tree visitVariableReference(VariableReferenceContext ctx) {
        var loc = getLocation(ctx);
        return findVariable(loc, ctx.IDENTIFIER().getText())
                /* ... and if you do find it, make it into an expression, ... */
                .map(decl -> (Tree) new VarRef(loc, decl))
                /* ... and if you fail, make it an error expression.  */
                .orElseGet(() -> new ErrorExpr(loc));
    }

    @Override
    public Tree visitFalseVal(FalseValContext ctx) {
        var loc = getLocation(ctx);
        return new BoolVal(loc, ctx.FALSE().getText());
    }

    @Override
    public Tree visitTrueVal(TrueValContext ctx) {
        var loc = getLocation(ctx);
        return new BoolVal(loc, ctx.TRUE().getText());
    }

    @Override
    public Tree visitGroupingOperator(GroupingOperatorContext ctx) {
        /* This one is easy.  */
        return visit(ctx.expr());
    }

    @Override
    public Tree visitArrayPart(ArrayPartContext ctx) {
        return visit(ctx.expr());
    }

    @Override
    public Tree visitStringLit(StringLitContext ctx) {
        var loc = getLocation(ctx);
        return new StringLit(loc, ctx.getText());
    }

    @Override
    public Tree visitFuncCall(FuncCallContext ctx) {
        return visit(ctx.functionCall());
    }

    @Override
    public Tree visitVectorConstructor(VectorConstructorContext ctx) {
        /* This one is easy, too - the rule just invokes vectorLiteral.  */
        return visit(ctx.vectorLiteral());
    }

    @Override
    public Tree visitArrayVarAccess(ArrayVarAccessContext ctx) {
        return visit(ctx.arrayAccess());

    }

    @Override
    public Tree visitVectorLiteral(VectorLiteralContext ctx) {
        var loc = getLocation(ctx);
        /* It's kinda like a function.  */
        var args = ctx.expr()
                /* Take all the parsed arguments, ... */
                .stream()
                /* ... visit them using this visitor, ... */
                .map(this::visit)
                /* ... then cast them to expressions, ...  */
                .map(x -> (Expr) x)
                /* ... and put them into a list.  */
                .toList();
        return new VectorExpr(loc, args);
    }

    /* Helpers.  */

    /**
     * Returns the range that this subtree is in.
     */
    private static Location getLocation(ParserRuleContext context) {
        return getLocation(context.getStart())
                .span(getLocation(context.getStop()));
    }

    /**
     * Returns the location this terminal is in.
     */
    private static Location getLocation(TerminalNode term) {
        return getLocation(term.getSymbol());
    }

    /**
     * Returns the location this token is in.
     */
    private static Location getLocation(Token token) {
        /* The token starts at the position ANTLR provides us.  */
        var start = new Position(token.getLine(), token.getCharPositionInLine());

        /* But it does not provide a convenient way to get where it ends, so we
           have to calculate it based on length.  */
        assert !token.getText().contains("\n")
                : "CSTtoASTConverter assumes single-line tokens";
        var length = token.getText().length();
        assert length > 0;

        /* And then put it together.  */
        var end = new Position(start.line(), start.column() + length - 1);
        return new Location(start, end);
    }
}
