package fr.oreostudios.elsa.personality;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersonalityEngineTest {
    @Test
    void personalityChangesGradually() {
        var engine = new PersonalityEngine();
        engine.learn(new PersonalityProfile(1, 1, 1, 1, 1), 1);
        assertEquals(0.5025, engine.snapshot().openness(), 0.000001);
    }
}
