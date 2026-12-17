package fr.oreostudios.elsa.conversation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TurnTakingEngineTest {
    @Test
    void respectsSpeakingAndRomanticBoundaries() {
        var engine = new TurnTakingEngine();
        var speaking = new ConversationContext(false,false,true,true,false,false,900,40000);
        var quiet = new ConversationContext(false,false,true,false,false,false,900,40000);
        assertFalse(engine.maySpeak(speaking, InitiativeKind.SOCIAL_COMMENT));
        assertTrue(engine.maySpeak(quiet, InitiativeKind.SOCIAL_COMMENT));
        assertFalse(engine.maySpeak(quiet, InitiativeKind.ROMANTIC));
    }
}
