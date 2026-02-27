package rs.raf.tormentor.vm;

import java.io.PrintStream;
import java.util.List;

public sealed interface Value {
    void print(PrintStream stream);

    record Number(double number) implements Value {
        @Override
        public void print(PrintStream out) {
            out.print(number);
        }
    }

    record Boolean(boolean value) implements Value {
        @Override
        public void print(PrintStream stream) {
            stream.print(value);
        }
    }

    record String(java.lang.String value) implements Value {
        @Override
        public void print(PrintStream stream) {
            stream.print(value);
        }
    }

    record Array(List<Value> elements) implements Value {
        @Override
        public void print(PrintStream stream) {
            stream.print("[");
            var first = true;
            for (Value element : elements) {
                if (!first) {
                    stream.print(", ");
                }
                first = false;
                element.print(stream);
            }
            stream.print("]");
        }

        public void setElement(int index, Value value) {
            if (index < elements.size()) {
                elements.set(index, value);
            }
        }
    }


    record Closure(Blob code, Value[] upvalues, int localCount) implements Value {
        @Override
        public void print(PrintStream out) {
            out.printf("<function %s>", System.identityHashCode(code));
        }
    }
}
