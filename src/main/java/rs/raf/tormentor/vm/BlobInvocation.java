package rs.raf.tormentor.vm;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@RequiredArgsConstructor
public class BlobInvocation {
    private final List<Value> operandStack = new ArrayList<>();
    private final Blob blob;
    private final Value[] upvalues;
    private final Value[] locals;
    private final int prevIp;

    public BlobInvocation(Blob blob) {
        this(blob, null, null, -1);
    }
}
