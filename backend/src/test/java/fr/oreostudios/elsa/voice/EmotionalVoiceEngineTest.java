package fr.oreostudios.elsa.voice;

import fr.oreostudios.elsa.affect.EmotionState;
import fr.oreostudios.elsa.affect.EmotionType;
import java.time.Instant;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmotionalVoiceEngineTest {
    @Test
    void neutralAndSadVoiceDiffer() {
        var engine = new EmotionalVoiceEngine();
        assertEquals(1, engine.plan(List.of()).speed(), 0.00001);
        var sad = new EmotionState(EmotionType.SADNESS, 1, 1, "event", null, Instant.EPOCH);
        assertEquals(0.8, engine.plan(List.of(sad)).speed(), 0.00001);
    }
}
