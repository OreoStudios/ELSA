package fr.oreostudios.elsa.memory;

import java.util.ArrayDeque;
import java.util.List;

public final class WorkingMemory {
    private final ArrayDeque<String> entries = new ArrayDeque<>();
    private final int capacity;

    public WorkingMemory(int capacity) {
        if (capacity < 1 || capacity > 100) {
            throw new IllegalArgumentException("Invalid capacity");
        }
        this.capacity = capacity;
    }

    public synchronized void add(String observation) {
        if (observation == null || observation.isBlank()
            || observation.length() > 16000) {
            throw new IllegalArgumentException("Invalid observation");
        }
        if (entries.size() == capacity) entries.removeFirst();
        entries.addLast(observation);
    }

    public synchronized List<String> snapshot() {
        return List.copyOf(entries);
    }

    public synchronized void clear() {
        entries.clear();
    }
}
