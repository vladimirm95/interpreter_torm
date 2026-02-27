package rs.raf.tormentor.vm;

import lombok.Data;
import rs.raf.tormentor.ast.FunctionDecl;

@Data
public class Function {
    private Blob code;
    private UpValueMapEntry[] upValueMap;
    private int localCount = -1;
    private FunctionDecl functionDecl;
}
