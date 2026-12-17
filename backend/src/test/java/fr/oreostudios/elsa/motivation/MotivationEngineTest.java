package fr.oreostudios.elsa.motivation;

import java.time.Instant;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MotivationEngineTest {
    @Test
    void strongestEligibleDriveWins() {
        var engine = new MotivationEngine();
        var goal = engine.propose(Map.of(Drive.CURIOSITY, 0.9,
            Drive.REST, 0.7), Instant.EPOCH).orElseThrow();
        assertEquals(Drive.CURIOSITY, goal.drive());
        assertTrue(engine.propose(Map.of(Drive.REST, 0.2), Instant.EPOCH).isEmpty());
    }
}
