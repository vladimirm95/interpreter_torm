package rs.raf.tormentor.compiler;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import rs.raf.tormentor.ast.Declaration;
import rs.raf.tormentor.vm.Blob;
import rs.raf.tormentor.vm.UpValueMapEntry;

import java.util.IdentityHashMap;

@Getter
@RequiredArgsConstructor
public class InTransitionBlob {
    private final Blob code;
    private final IdentityHashMap<Declaration, Integer> localSlots;
    public record UpValueSlotInfo(int slotNumber, UpValueMapEntry entry) {}
    private final IdentityHashMap<Declaration, UpValueSlotInfo> upValueSlots;
    private final InTransitionBlob previousBlob;

    private int localDepth = 0;
    private int maxLocalDepth = 0;

    public void setLocalDepth(int localDepth) {
        if ((this.localDepth = localDepth) > maxLocalDepth) {
            maxLocalDepth = localDepth;
        }
    }
}
