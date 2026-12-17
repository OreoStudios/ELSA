package fr.oreostudios.elsa.social;

import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SpeakerRecognitionEngineTest {
    @Test
    void rejectsAmbiguousMatches() {
        var vector = new double[192];
        vector[0] = 1;
        var engine = new SpeakerRecognitionEngine();
        var id = UUID.randomUUID();
        assertEquals(id, engine.match(vector, Map.of(id, vector), 0.8, 0.1).personId());
        assertFalse(engine.match(vector, Map.of(id, vector,
            UUID.randomUUID(), vector), 0.8, 0.1).recognized());
    }
}
