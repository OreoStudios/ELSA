package fr.oreostudios.elsa.memory;

import java.util.List;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class MemoryService {
    private final JdbcTemplate jdbc;

    public MemoryService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public UUID remember(MemoryKind kind, String content,
                         String provenance, double confidence) {
        if (kind == null || content == null || content.isBlank()
            || content.length() > 16000 || provenance == null
            || provenance.isBlank() || provenance.length() > 512
            || !Double.isFinite(confidence) || confidence < 0 || confidence > 1) {
            throw new IllegalArgumentException("Invalid memory");
        }
        UUID id = UUID.randomUUID();
        jdbc.update("""
            INSERT INTO memory_entry (id, kind, content, provenance, confidence)
            VALUES (?, ?, ?, ?, ?)
            """, id, kind.name(), content, provenance, confidence);
        return id;
    }

    public List<MemoryEntry> recent(MemoryKind kind, int limit) {
        if (limit < 1 || limit > 100) {
            throw new IllegalArgumentException("Invalid limit");
        }
        return jdbc.query("""
            SELECT * FROM memory_entry WHERE kind = ?
            ORDER BY created_at DESC, id LIMIT ?
            """, (rs, row) -> new MemoryEntry(
                rs.getObject("id", UUID.class),
                MemoryKind.valueOf(rs.getString("kind")),
                rs.getString("content"), rs.getString("provenance"),
                rs.getDouble("confidence"), rs.getTimestamp("created_at").toInstant()),
            kind.name(), limit);
    }
}
