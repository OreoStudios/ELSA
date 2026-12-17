package fr.oreostudios.elsa.learning;

import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExperienceLearningEngineTest {
    @Test
    void unexpectedOutcomeUpdatesRewardEstimateGradually() {
        var e = new Experience(UUID.randomUUID(), "expected", "observed",
            0.8, 0.2, 1, Instant.EPOCH);
        var signal = new ExperienceLearningEngine().evaluate(e);
        assertEquals(-0.6, signal.predictionError(), 0.00001);
        assertEquals(0.74, signal.proposedReward(), 0.00001);
    }
}
