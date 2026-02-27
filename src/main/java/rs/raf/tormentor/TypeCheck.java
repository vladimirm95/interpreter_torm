package rs.raf.tormentor;

import org.antlr.v4.runtime.misc.Pair;
import rs.raf.tormentor.ast.*;

import java.util.ArrayList;
import java.util.List;

public class TypeCheck {
    private final Tormentor tormentor;
    private FunctionDecl currentFunction;
    private Boolean hasReturn;
    private final List<FunctionDecl> functions = new ArrayList<>();
    private final List<String> numberFormats = new ArrayList<>();

    public TypeCheck(Tormentor tormentor) {
        this.tormentor = tormentor;
        numberFormats.add("int");
        numberFormats.add("float");
        numberFormats.add("double");
    }

    public void typeCheck(StatementList block) {
        /* Typecheck all statements.  */
        block.getStmts().forEach(this::typeCheck);
    }

    private void typeCheck(Statement stmt_) {
        switch (stmt_) {
            case PrintStmt stmt -> stmt.getArgs().forEach(this::typeCheck);
            case FunctionDecl functionDeclaration -> {
                FunctionDecl oldFunctionDeclaration = currentFunction;
                functions.add(functionDeclaration);
                try {
                    currentFunction = functionDeclaration;

                    if (functionDeclaration.getBody() != null) {
                        for (Statement stmt : functionDeclaration.getBody().getStmts()) {
                            hasReturn = stmt instanceof ReturnStmt;
                        }

                        if (!hasReturn && !functionDeclaration.getReturnType().userReadableName().equals("void")) {
                            tormentor.error(functionDeclaration.getLocation(), "FunctionDeclaration: Function \"%s\" of type %s doesn't have a return type!", functionDeclaration.getName(), functionDeclaration.getReturnType().userReadableName());
                        }

                        typeCheck(functionDeclaration.getBody());
                    }
                } finally {
                    currentFunction = oldFunctionDeclaration;
                }
            }
            case ArrayDeclarationStmt arrayDeclarationStmt -> {
                int values = arrayDeclarationStmt.getValues().size();
                if (arrayDeclarationStmt.getArraySize() < values) {
                    tormentor.error(arrayDeclarationStmt.getLocation(), "ArrayDeclaration: Array size mismatch!");
                }

                if (values > 0) {
                    boolean equalTypes = false;
                    for (Expr expr : arrayDeclarationStmt.getValues()) {
                        expr = typeCheck(expr);
                        String type = arrayDeclarationStmt.getDeclaredType().userReadableName();
                        String exprType = expr.getResultType().userReadableName();
                        if (type.equals(exprType)) {
                            equalTypes = true;
                        }
                    }

                    if (!equalTypes) {
                        tormentor.error(arrayDeclarationStmt.getLocation(), "ArrayDeclaration: Array declared type and array initialization value types do not match!");
                    }
                }
            }
            case Declaration stmt -> {
            /* The type of the left-hand side of a 'let' statement is the same
               as the type of the right-hand side.  This is type deduction.  */
                if (stmt.getDeclaredType().userReadableName().equals("void")) {
                    tormentor.error(stmt.getLocation(), "Declaration: Declared variable must not be type of void!");
                }
                else {
                    var newValue = typeCheck(stmt.getValue());
                    var newValueResultType = newValue.getResultType().userReadableName();
                    var declaredType = stmt.getDeclaredType().userReadableName();
                    if (!newValueResultType.equals(declaredType)) {
                        if (newValueResultType.equals("int") && (declaredType.equals("double") || declaredType.equals("float"))) {
                            stmt.setValue(newValue);
                            stmt.setDeclaredType(newValue.getResultType());
                        }
                        else if (newValueResultType.equals("double") && (declaredType.equals("int") || declaredType.equals("float"))) {
                            stmt.setValue(newValue);
                            stmt.setDeclaredType(newValue.getResultType());
                        }
                        else if (newValueResultType.equals("float") && (declaredType.equals("double") || declaredType.equals("int"))) {
                            stmt.setValue(newValue);
                            stmt.setDeclaredType(newValue.getResultType());
                        }
                        else {
                            if (newValue instanceof FunctionCall functionCall) {
                                String returnValue = functionCall.getResultType().userReadableName();
                                String functionName = functionCall.getFunctionName();
                                tormentor.error(stmt.getLocation(), "Declaration: Cannot set the value of function \"%s\" which returns %s to a variable of type %s!", functionName, returnValue, declaredType);
                            }
                            else {
                                tormentor.error(stmt.getLocation(), "Declaration: Cannot set the value of type %s to a variable '%s' of type %s!", stmt.getName(), newValueResultType, declaredType);
                            }
                        }
                    }
                    else {
                        stmt.setValue(newValue);
                        stmt.setDeclaredType(newValue.getResultType());
                    }
                }
            }
            case ExprStmt stmt -> stmt.setExpr(typeCheck(stmt.getExpr()));
            case StatementList stmt -> typeCheck(stmt);
            case Argument _, Arguments _ -> {
                {/* Nothing to do.  */}
            }

            case ReadStmt readStmt -> {
                boolean correctTypes = false;

                int argsCount = readStmt.getArgs().size();
                int varsCount = readStmt.getVars().size();

                if (argsCount != varsCount) {
                    tormentor.error(readStmt.getLocation(), "ReadStatement: Argument count mismatch!");
                }

                for (int i = 0; i < readStmt.getArgs().size(); i++) {
                    String artType = readStmt.getArgs().get(i).userReadableName();
                    String varType = readStmt.getVars().get(i).getDeclaredType().userReadableName();
                    correctTypes = artType.equals(varType);
                }

                if (!correctTypes) {
                    tormentor.error(readStmt.getLocation(), "ReadStatement: Argument type mismatch!");
                }
            }

            case IncrementStmt stmt -> {
                String resultType;
                Expr value;
                if (stmt.getValue() == null) {
                    Declaration de = stmt.getDeName();
                    resultType = de.getDeclaredType().userReadableName();
                    value = typeCheck(de.getValue());
                }
                else {
                    value = typeCheck(stmt.getValue());
                    resultType = value.getResultType().userReadableName();
                }

                if (!numberFormats.contains(resultType) && !resultType.equals("string")) {
                    tormentor.error(stmt.getLocation(), "Increment statement: Result type mismatch!");
                }
                else {
                    stmt.setValue(value);
                }
            }
            case DecrementStmt stmt -> {
                String resultType;
                Expr value;
                if (stmt.getValue() == null) {
                    Declaration de = stmt.getDeName();
                    resultType = de.getDeclaredType().userReadableName();
                    value = typeCheck(de.getValue());
                }
                else {
                    value = typeCheck(stmt.getValue());
                    resultType = value.getResultType().userReadableName();
                }

                if (!numberFormats.contains(resultType) && !resultType.equals("string")) {
                    tormentor.error(stmt.getLocation(), "Decrement statement: Result type mismatch!");
                }
                else {
                    stmt.setValue(value);
                }
            }

            case ForStmt stmt -> {
                for (Statement statement : stmt.getBody()) {
                    typeCheck(statement);
                }
            }

            case InitializationStmt stmt -> stmt.setValue(typeCheck(stmt.getValue()));

            case ReturnStmt returnStatement -> {
                var cfn = currentFunction.getName();
                var rt = currentFunction.getReturnType ();
                var needsReturn = !(rt instanceof VoidType);
                var hasReturn = returnStatement.getValue () != null;

                if (!needsReturn && hasReturn)
                    tormentor.error (returnStatement.getValue ().getLocation (),
                            "ReturnStmt: Function '%s' does not return a value, but one was given",
                            cfn);

                if (hasReturn && needsReturn) {
                    var functionType = rt.userReadableName();
                    Expr returnValue;
                    String resultType;
                    if (returnStatement.getValue() instanceof VarRef varRef) {
                        resultType = varRef.getVariable().getDeclaredType().userReadableName();

                        if (!functionType.equals(resultType)) {
                            tormentor.error (returnStatement.getValue ().getLocation (),
                                    "ReturnStmt: Function '%s' return value of '%s' does not match returned value '%s' of type '%s'",
                                    cfn, functionType, varRef.getVariable().getName(), resultType);
                        }
                        else {
                            returnStatement.setValue (typeCheck(returnStatement.getValue()));
                        }
                    }
                    else {
                        returnValue = typeCheck(returnStatement.getValue());
                        resultType = returnValue.getResultType().userReadableName();
                        Object value = null;
                        switch (returnValue) {
                            case NumberLit numberLit -> value = numberLit.getValue();
                            case StringLit stringLit -> value = stringLit.getValue();
                            case BoolVal boolVal -> value = boolVal.getValue();
                            default -> {
                            }
                        }

                        if (!functionType.equals(resultType)) {
                            tormentor.error (returnStatement.getValue ().getLocation (),
                                    "ReturnStmt: Function '%s' return value of '%s' does not match returned value '%s' of type '%s'",
                                    cfn, functionType, value, resultType);
                        }
                        else {
                            returnStatement.setValue (typeCheck(returnStatement.getValue()));
                        }
                    }
                }
            }

            case UsingStmt _ -> {

            }

            case IfStmt stmt -> {
                Expr condition = typeCheck(stmt.getCondition());
                if (condition.getResultType() == null || !condition.getResultType().userReadableName().equals("bool")) {
                    tormentor.error(condition.getLocation(), "IfStmt: Condition inside of if statement must be boolean!");
                }
                for (Statement statement : stmt.getBody()) {
                    typeCheck(statement);
                }
            }

            case WhileStmt stmt -> {
                Expr condition = typeCheck(stmt.getCondition());
                if (!condition.getResultType().userReadableName().equals("bool")) {
                    tormentor.error(condition.getLocation(), "WhileStmt: Condition inside of while statement must be boolean!");
                }
                for (Statement statement : stmt.getBody()) {
                    typeCheck(statement);
                }
            }

            case ArrayInitializationStmt stmt -> {
                boolean equalTypes = false;
                for (Expr expr : stmt.getValues()) {
                    typeCheck(expr);
                    String type = stmt.getDeclaredType().userReadableName();
                    String exprType = expr.getResultType().userReadableName();
                    if (type.equals(exprType)) {
                        equalTypes = true;
                    }
                }

                if (!equalTypes) {
                    tormentor.error(stmt.getLocation(), "ArrayInitialization: Array declared type and array initialization value type do not match!");
                }
            }

            default -> throw new IllegalStateException("Unexpected value: " + stmt_);
        }
    }

    /** Type-checks an expression, inserting any implicit conversions if
     needed.  Returns the same expression except annotated with types and
     with implicit conversions added.  Alters argument.  */
    private Expr typeCheck(Expr expr_) {
        /* A few expressions are subclasses.  Check those separately.  */
        switch (expr_) {
            case ErrorExpr expr -> {
                /* Something went wrong.  Make up a result.  */
                expr.setResultType(tormentor.getIntType());
                return expr;
            }
            case BoolVal expr -> {
                if (!expr.getValue().equalsIgnoreCase("true") && !expr.getValue().equalsIgnoreCase("false")) {
                    tormentor.error(expr.getLocation(), "Variable of type bool expression must be true or false!");
                }
                expr.setResultType(tormentor.getBoolType());
                return expr;
            }
            case StringLit expr -> {
                expr.setResultType(tormentor.getStringType());
                return expr;
            }
            case NumberLit expr -> {
                /* Axiomatically a number.  */
                var value = expr.getValue();
                if (value >= Integer.MIN_VALUE && value <= Integer.MAX_VALUE && value == Math.floor(value)) {
                    expr.setResultType(tormentor.getIntType());
                } else if (value >= -Float.MAX_VALUE && value <= Float.MAX_VALUE) {
                    expr.setResultType(tormentor.getFloatType());
                }
                else {
                    expr.setResultType(tormentor.getDoubleType());
                }
                return expr;
            }
            case VarRef expr -> {
                /* Whatever the type of the variable we're looking at is.  */
                expr.setResultType(expr.getVariable().getDeclaredType());
                return expr;
            }
            case DecrementExpr expr -> {
                var type = expr.getDeclaredType().userReadableName();
                if (!numberFormats.contains(type)) {
                    tormentor.error(expr.getLocation(), "Cannot decrement variable of types string and bool!");
                }
                return expr;
            }
            case IncrementExpr expr -> {
                var type = expr.getDeclaredType().userReadableName();
                if (!numberFormats.contains(type)) {
                    tormentor.error(expr.getLocation(), "Cannot increment variable of types string and bool!");
                }
                return expr;
            }

            case ArrayAccessExpr expr -> {
                expr.setResultType(expr.getDeclaredType());
                ArrayDeclarationStmt ads = (ArrayDeclarationStmt) expr.getVarName();
                int index = expr.getArrayIndex();

                if (ads.getValues().isEmpty()) {
                    tormentor.error(expr.getLocation(), "ArrayAccessExpr: Cannot access the empty array!");
                }
                else if (index > ads.getValues().size()) {
                    tormentor.error(expr.getLocation(), "ArrayAccessExpr: Cannot access the index out of bounds!");
                }

                return expr;
            }

            case VectorExpr expr -> {
                /* We need to type check each of the arguments.  */
                /* Type-check and apply any conversions.  */
                expr.getElements().replaceAll(this::typeCheck);

            /* This language is entirely powered by type deduction.  To deduce
               a type of list, we'd need the least upper bound of all the
               element types, and then to convert each element to that least
               upper bound, as that will be the element type.

               However, our type system only does numbers and lists, which do
               not have a LUB ever, nor do two distinct list types, so we can
               take the type of the first element to be our LUB.

               If it is empty, eh, make it a list of numbers.  Whatever.  */

                if (expr.getElements().isEmpty()) {
                    expr.setResultType(tormentor.listOfType(tormentor.getIntType()));
                    return expr;
                }

                /* Element type.  */
                var eltType = expr.getElements().getFirst().getResultType();
                var vectorType = tormentor.listOfType(eltType);
                expr.setResultType(vectorType);

                /* Now we need to try to make the elements fit the vectors.  */
                expr.getElements().replaceAll(expr1 -> tryAndConvert(eltType, expr1));

                /* Done.  */
                return expr;
            }

            case FunctionCall expr -> {
                String functionName = expr.getFunctionName();
                List<Type> argumentTypes = new ArrayList<>();

                for (Expr arg : expr.getArgs()) {
                    typeCheck(arg);
                    argumentTypes.add(arg.getResultType());
                }

                FunctionDecl functionDecl = getFunction(functionName, argumentTypes);

                if (functionDecl == null) {
                    tormentor.error(expr.getLocation(),
                            "FunctionCall: Function '%s' with arguments %s not found.",
                            functionName, argumentTypes.stream().map(Type::userReadableName).toList()
                    );
                    return expr;
                }

                expr.setResultType(functionDecl.getReturnType());

                final var expectedArgsCount = functionDecl.getArgs().getArguments().size();
                final var argCount = expr.getArgs().size();
                if (argCount != expectedArgsCount) {
                    tormentor.error(expr.getLocation(),
                            "FunctionCall: Trying to call function '%s' with %d arguments, but expected %d.",
                            functionName, argCount, expectedArgsCount);
                    return expr;
                }

                for (int i = 0; i < argCount; i++) {
                    Type paramType = functionDecl.getArgs().getArguments().get(i).getDeclaration().getDeclaredType(); // Expected type for this argument
                    Expr arg = expr.getArgs().get(i); // Actual argument in the call

                    // Try to convert the argument to the expected type
                    tryAndConvert(paramType, arg); // This will throw an error if conversion fails
                }
                return expr;
            }
            case Expr _ -> {
                /* Checked below.  */
            }
        }

        /* We have a regular expression here.  */
        switch (expr_.getOperation()) {
            case ADD, ADDMULTIPLE, DIV, DIVMULTIPLE, MUL, MULMULTIPLE, POW, SUB, SUBMULTIPLE, INCREMENT, DECREMENT -> {
                /* Binary number expressions.  */
                expr_.setLhs(typeCheck(expr_.getLhs()));
                expr_.setRhs(typeCheck(expr_.getRhs()));

                if (expr_.getResultType() == null) {
                    if (expr_.getRhs().getResultType().userReadableName().equals(expr_.getLhs().getResultType().userReadableName())) {
                        expr_.setResultType(expr_.getRhs().getResultType());
                    }
                    else if (expr_.getLhs() == null) {
                        expr_.setResultType(expr_.getRhs().getResultType());
                    }
                    else {
                        expr_.setResultType(expr_.getLhs().getResultType());
                    }
                }

                Type type = expr_.getResultType();

                if (type instanceof DoubleType) {
                    expr_.setLhs(tryAndConvert(tormentor.getDoubleType(), expr_.getLhs()));
                    expr_.setRhs(tryAndConvert(tormentor.getDoubleType(), expr_.getRhs()));
                    expr_.setResultType(tormentor.getDoubleType());
                }
                else if (type instanceof IntType) {
                    expr_.setLhs(tryAndConvert(tormentor.getIntType(), expr_.getLhs()));
                    expr_.setRhs(tryAndConvert(tormentor.getIntType(), expr_.getRhs()));
                    expr_.setResultType(tormentor.getIntType());
                }
                else if (type instanceof FloatType) {
                    expr_.setLhs(tryAndConvert(tormentor.getFloatType(), expr_.getLhs()));
                    expr_.setRhs(tryAndConvert(tormentor.getFloatType(), expr_.getRhs()));
                    expr_.setResultType(tormentor.getFloatType());
                }

                return expr_;
            }
            case OR, LOGICAL_OR, AND, LOGICAL_AND -> {
                Pair<String, String> pair = getLhsAndRhs(expr_);
                if (!pair.a.equals("bool") || !pair.b.equals("bool")) {
                    tormentor.error(expr_.getLocation(), "Logical operations require boolean types, but got %s and %s", pair.a, pair.b);
                }
                expr_.setResultType(new BoolType());
                return expr_;
            }

            case NOT, LOGICAL_NOT -> {
                Pair<String, String> pair = getLhsAndRhs(expr_);
                if (!pair.a.equals("bool")) {
                    tormentor.error(expr_.getLocation(), "Logical NOT requires a boolean type, but got %s", pair.a);
                }
                expr_.setResultType(new BoolType());
                return expr_;
            }

            case GREATER_EQUAL, GREATER, LESS_EQUAL, LESS, EQUAL_TO, NOT_EQUAL_TO -> {
                Pair<String, String> pair = getLhsAndRhs(expr_);
                if (!areTypesCompatible(pair.a, pair.b)) {
                    tormentor.error(expr_.getLocation(), "Cannot compare %s to %s", pair.a, pair.b);
                }
                expr_.setResultType(new BoolType());
                return expr_;
            }
            case VALUE ->
                /* Shouldn't be possible.  */
                    throw new IllegalStateException();
        }

        throw new IllegalStateException();
    }

    public FunctionDecl getFunction(String name, List<Type> argumentTypes) {
        for (FunctionDecl func : functions) {
            if (func.getName().equals(name)) {
                List<Type> funcArgumentTypes = new ArrayList<>();
                for (Argument arg : func.getArgs().getArguments()) {
                    funcArgumentTypes.add(arg.getDeclaration().getDeclaredType());
                }

                if (funcArgumentTypes.equals(argumentTypes)) {
                    return func;
                }
            }
        }
        return null;
    }

    /** Attempts to make the expression EXPR fit into a place of type TO.  */
    private Expr tryAndConvert(Type to, Expr expr) {
        /* We expect the EXPR to be typechecked.  */
        assert expr.getResultType() != null : "expr " + expr + " not checked";

        /* Here we could add any conversions we deem necessary.  */
        if (!expr.getResultType().equals(to)) {
            tormentor.error(expr.getLocation(),
                    "Cannot use a value of type '%s' where type '%s' is needed",
                    expr.getResultType().userReadableName(),
                    to.userReadableName());
        }

        return expr;
    }

    private Pair<String, String> getLhsAndRhs(Expr expr_) {
        var lhsResultType = expr_.getLhs().getResultType();
        var rhsResultType = expr_.getRhs().getResultType();

        String lhsType;
        String rhsType;

        if (lhsResultType == null) {
            Expr lhsTypeExpr = typeCheck(expr_.getLhs());
            lhsType = lhsTypeExpr.getResultType().userReadableName();
        }
        else {
            lhsType = lhsResultType.userReadableName();
        }

        if (rhsResultType == null) {
            Expr rhsTypeExpr = typeCheck(expr_.getRhs());
            rhsType = rhsTypeExpr.getResultType().userReadableName();
        }
        else {
            rhsType = rhsResultType.userReadableName();
        }

        return new Pair<>(lhsType, rhsType);
    }

    private boolean areTypesCompatible(String lhsType, String rhsType) {
        if (numberFormats.contains(lhsType) && numberFormats.contains(rhsType)) {
            return true;
        }

        if (lhsType.equals("string") && rhsType.equals("string")) {
            return true;
        }

        return lhsType.equals("bool") && rhsType.equals("bool");
    }
}