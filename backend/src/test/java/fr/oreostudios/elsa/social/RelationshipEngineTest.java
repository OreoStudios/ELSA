package fr.oreostudios.elsa.social;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RelationshipEngineTest {
    @Test
    void relationshipsStartNeutralAndEvolveFromEvidence() {
        var id = UUID.randomUUID();
        var initial = RelationshipProfile.initial(id);
        var evidence = new RelationshipProfile(id, 1, 1, 1, 1, 1, 1, 1, 1);
        var updated = new RelationshipEngine().learn(initial, evidence, 1, false);
        assertEquals(0.02, updated.friendship(), 0.00001);
        assertEquals(0, updated.attraction(), 0.00001);
    }
}
