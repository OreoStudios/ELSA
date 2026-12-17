package fr.oreostudios.elsa.memory;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WorkingMemoryTest {
    @Test
    void evictsOldestObservation() {
        var memory = new WorkingMemory(2);
        memory.add("first");
        memory.add("second");
        memory.add("third");
        assertEquals(List.of("second", "third"), memory.snapshot());
        memory.clear();
        assertTrue(memory.snapshot().isEmpty());
    }
}
