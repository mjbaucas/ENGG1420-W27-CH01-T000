public class LabSession {
    private final int capacity;
    private int reserved;
    public LabSession(int capacity) {
        // Provided guard: retain this validation.
        if (capacity < 1 || capacity > 200) {
            throw new IllegalArgumentException("capacity must be 1–200");
        }
        this.capacity = capacity;
        this.reserved = 0;
    }
    public boolean reserve(int seats) {
        if (seats > remaining()) return false;
        reserved += seats;
        return true;
    }
    public int remaining() {
        return capacity - reserved;
    }
}
