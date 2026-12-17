package fr.oreostudios.elsa.affect;

import java.time.Instant;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmotionEngineTest {
    @Test
    void emotionsCoexistAndDecay() {
        var engine = new EmotionEngine();
        var now = Instant.EPOCH;
        engine.appraise(new EmotionState(EmotionType.JOY, 1, 1, "event", null, now));
        engine.appraise(new EmotionState(EmotionType.FEAR, 0.6, 1, "event", null, now));
        assertEquals(2, engine.snapshot(now).size());
        var joy = engine.snapshot(now.plusSeconds(1800)).stream()
            .filter(s -> s.type() == EmotionType.JOY).findFirst().orElseThrow();
        assertEquals(0.5, joy.intensity(), 0.00001);
    }
}
