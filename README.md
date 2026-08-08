# Tormentor

A statically-typed programming language with its own compiler and stack-based virtual machine, written in Java. Tormentor takes source code all the way from text to executable bytecode: it scans and parses the input, builds a typed abstract syntax tree, checks types before execution, compiles to bytecode, and runs that bytecode on a custom VM that supports first-class closures.

## What it does

Tormentor implements a complete language pipeline end to end:

```
Source (.torm)
   -> Scanner        (tokenizes the input via an ANTLR grammar)
   -> Parser         (builds a concrete syntax tree)
   -> CST -> AST      (lowers the parse tree into a 44-node abstract syntax tree)
   -> Type checker   (validates types across the whole program before running)
   -> Compiler       (emits bytecode for the virtual machine)
   -> Virtual machine (executes the bytecode on a stack-based VM)
```

At each stage the runtime can print its intermediate representation (syntax tree, AST, typed AST, and the compiled bytecode assembly), which makes the whole pipeline easy to inspect and debug.

## Language features

- **Static typing** with `int`, `float`, `double`, `bool`, `string`, `void`, and `array[...]` types, verified by a dedicated type-checking pass before any code runs
- **Functions** with typed parameters and return values
- **First-class closures** that capture variables from an enclosing scope, implemented in the VM through an upvalue mechanism
- **Control flow**: `if` / `else`, `for`, and `while`
- **Arrays and vectors**, with indexing and element assignment
- **Arithmetic** including `+`, `-`, `*`, `/`, exponentiation (`^`), and compound assignment (`+=`, `-=`, `*=`, `/=`, `++`, `--`)
- **Boolean logic** with both symbolic (`&&`, `||`, `!`) and word (`and`, `or`, `not`) operators
- **Console I/O** via `print(...)` and `read(...)`
- **Comments**: line (`//`) and block (`/* ... */`)

## Example

```
int factorial(int n) {
    if (n <= 1) {
        return 1;
    }
    return n * factorial(n - 1);
}

int result = factorial(5);
print(result);
```

## Architecture

The virtual machine is stack-based and runs a 32-opcode instruction set covering
constant loading, local/global/upvalue access, arithmetic and comparison,
array allocation and access, jumps, function calls, closure construction, and I/O.

Closures are the most involved part of the VM. When a function that references
an outer variable is compiled, the compiler records an *upvalue map* describing
where each captured value comes from (an enclosing local or an enclosing
upvalue). At runtime the `BUILD_CLOSURE` opcode uses that map to bind the
captured values into the closure, and `GET_UPVALUE` reads them back during
execution. This is the same approach used by runtimes such as Lua.

### Project layout

```
src/main/antlr4/tormentor/parser/Tormentor.g4   ANTLR grammar (lexer + parser rules)
src/main/java/rs/raf/tormentor/
    Scanner.java, Parser.java                   front end
    ast/                                        AST node classes + CST->AST converter
    TypeCheck.java                              static type checker
    compiler/Compiler.java                      AST -> bytecode
    vm/VM.java, vm/Instruction.java             stack-based virtual machine
src/main/java/rs/raf/Main.java                  entry point (REPL + file runner)
```

## Tech stack

- Java 23
- ANTLR 4.13 (grammar-driven lexing and parsing)
- Maven (build, ANTLR code generation)
- Lombok

## Running it

### Prerequisites

- JDK 23
- Maven

### Build

```bash
mvn clean package
```

Maven runs the ANTLR plugin to generate the lexer and parser from the grammar,
then compiles the project.

### Run a program from a file

```bash
mvn exec:java -Dexec.mainClass=rs.raf.Main -Dexec.args="path/to/program.torm"
```

### Run the interactive REPL

Start it with no arguments and type statements at the `>` prompt (type `exit` to quit):

```bash
mvn exec:java -Dexec.mainClass=rs.raf.Main
```

In both modes the runtime prints the syntax tree, the AST, the typed AST, and
the compiled bytecode before executing the program, so you can watch the input
travel through every stage of the pipeline.
