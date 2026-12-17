package fr.oreostudios.elsa.learning;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConsolidationEngineTest {
    @Test
    void uncertainEvidenceIsExcluded() {
        var uncertain = new Experience(UUID.randomUUID(), "a", "b", 0, 1, 0.2, Instant.EPOCH);
        var reliable = new Experience(UUID.randomUUID(), "a", "c", 0, 0.8, 0.9, Instant.EPOCH);
        assertEquals(List.of(reliable),
            new ConsolidationEngine().select(List.of(uncertain, reliable), 1));
    }
}
