package fr.oreostudios.elsa.attention;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AttentionEngineTest {
    @Test
    void staleStimuliAreIgnored() {
        var now = Instant.EPOCH.plusSeconds(600);
        var stale = new Stimulus(UUID.randomUUID(), "old", 1, Instant.EPOCH);
        var fresh = new Stimulus(UUID.randomUUID(), "new", 0.5, now);
        assertEquals(fresh, new AttentionEngine().select(List.of(stale, fresh), now)
            .orElseThrow());
    }
}
