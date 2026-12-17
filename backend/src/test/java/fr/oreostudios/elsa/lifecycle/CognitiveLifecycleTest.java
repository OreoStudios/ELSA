package fr.oreostudios.elsa.lifecycle;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CognitiveLifecycleTest {
    @Test
    void stoppedLifecycleCannotResumeImplicitly() {
        var lifecycle = new CognitiveLifecycle();
        lifecycle.transition(CognitivePhase.REFLECTION);
        lifecycle.stop();
        assertEquals(CognitivePhase.STOPPED, lifecycle.phase());
        assertThrows(IllegalStateException.class,
            () -> lifecycle.transition(CognitivePhase.ACTIVE));
    }
}
