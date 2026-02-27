package rs.raf.tormentor.vm;

import java.util.ArrayList;
import java.util.List;

public record Blob(List<Instruction> code, List<Object> constantTable) {
    public Blob() {
        this(new ArrayList<>(), new ArrayList<>());
    }

    public List<Instruction> code() {
        return code;
    }

    public int addInstruction(Instruction instruction) {
        var newInstructionIP = code().size();
        code().add(instruction);
        return newInstructionIP;
    }
}
