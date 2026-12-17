package fr.oreostudios.elsa.world;

import java.util.List;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class WorldModel {
    private final JdbcTemplate jdbc;

    public WorldModel(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public UUID observe(String subject, String predicate, String object,
                        String provenance, double confidence) {
        for (String value : new String[]{subject, predicate, object, provenance}) {
            if (value == null || value.isBlank() || value.length() > 4096) {
                throw new IllegalArgumentException("Invalid observation");
            }
        }
        if (!Double.isFinite(confidence) || confidence < 0 || confidence > 1) {
            throw new IllegalArgumentException("Invalid confidence");
        }
        UUID id = UUID.randomUUID();
        jdbc.update("""
            INSERT INTO world_belief
            (id, subject, predicate, object_value, provenance, confidence)
            VALUES (?, ?, ?, ?, ?, ?)
            """, id, subject, predicate, object, provenance, confidence);
        return id;
    }

    public List<Belief> evidence(String subject, String predicate) {
        return jdbc.query("""
            SELECT * FROM world_belief WHERE subject = ? AND predicate = ?
            ORDER BY observed_at DESC, id LIMIT 100
            """, (rs, row) -> new Belief(rs.getObject("id", UUID.class),
                rs.getString("subject"), rs.getString("predicate"),
                rs.getString("object_value"), rs.getString("provenance"),
                rs.getDouble("confidence"), rs.getTimestamp("observed_at").toInstant()),
            subject, predicate);
    }
}
