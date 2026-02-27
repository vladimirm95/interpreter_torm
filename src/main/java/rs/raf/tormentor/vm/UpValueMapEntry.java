package rs.raf.tormentor.vm;

public record UpValueMapEntry(UpValueLocation location, int slot) {
    public enum UpValueLocation {
        UPVALUE,
        LOCAL
    }

    public String format() {
        return "%c%d".formatted(location.name().charAt(0), slot);
    }
}
