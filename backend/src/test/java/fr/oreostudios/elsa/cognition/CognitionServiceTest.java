package fr.oreostudios.elsa.cognition;

import fr.oreostudios.elsa.inference.InferenceGateway;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CognitionServiceTest {
    @Test
    void delegatesValidMessage() {
        var gateway = mock(InferenceGateway.class);
        when(gateway.generate(anyString())).thenReturn("Bonjour");
        assertEquals("Bonjour", new CognitionService(gateway).respond("Salut"));
        verify(gateway).generate(contains("Salut"));
    }

    @Test
    void rejectsBlankMessage() {
        var gateway = mock(InferenceGateway.class);
        assertThrows(IllegalArgumentException.class,
            () -> new CognitionService(gateway).respond(" "));
        verifyNoInteractions(gateway);
    }
}
