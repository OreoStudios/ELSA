package fr.oreostudios.elsa.consent;

import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

class ConsentServiceTest {
    @Test
    void missingConsentIsDenied() {
        var jdbc = mock(JdbcTemplate.class);
        var subject = UUID.randomUUID();
        when(jdbc.queryForObject(anyString(), eq(Boolean.class),
            eq(subject), eq("AMBIENT_AUDIO"))).thenReturn(false);
        assertFalse(new ConsentService(jdbc)
            .isGranted(subject, ConsentScope.AMBIENT_AUDIO));
    }
}
