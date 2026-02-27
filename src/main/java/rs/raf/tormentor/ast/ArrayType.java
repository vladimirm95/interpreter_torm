package rs.raf.tormentor.ast;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ArrayType implements Type {
    private Type elementType;

    public ArrayType(Type elementType) {
        this.elementType = elementType;
    }

    @Override
    public String userReadableName() {
        return elementType.userReadableName() + "[]";
    }
}
