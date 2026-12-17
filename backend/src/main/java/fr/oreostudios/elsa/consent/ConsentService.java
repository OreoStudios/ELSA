package fr.oreostudios.elsa.consent;

import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class ConsentService {
    private final JdbcTemplate jdbc;

    public ConsentService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public boolean isGranted(UUID subject, ConsentScope scope) {
        return Boolean.TRUE.equals(jdbc.queryForObject("""
            SELECT EXISTS (SELECT 1 FROM consent_state
            WHERE subject_id = ? AND scope = ? AND granted)
            """, Boolean.class, subject, scope.name()));
    }

    public void recordDecision(UUID subject, ConsentScope scope, boolean granted) {
        jdbc.update("""
            INSERT INTO consent_state (subject_id, scope, granted)
            VALUES (?, ?, ?)
            ON CONFLICT (subject_id, scope) DO UPDATE
            SET granted = EXCLUDED.granted, updated_at = CURRENT_TIMESTAMP
            """, subject, scope.name(), granted);
    }
}
