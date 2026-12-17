package fr.oreostudios.elsa.identity;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class IdentityService {
    private final JdbcTemplate jdbc;

    public IdentityService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public ElsaIdentity getOrCreate() {
        jdbc.update("""
            INSERT INTO elsa_identity (singleton, id, name)
            VALUES (true, ?, 'ELSA')
            ON CONFLICT (singleton) DO NOTHING
            """, UUID.randomUUID());
        return jdbc.queryForObject("""
            SELECT id, name, created_at FROM elsa_identity
            WHERE singleton = true
            """, (rs, row) -> new ElsaIdentity(
                rs.getObject("id", UUID.class), rs.getString("name"),
                rs.getTimestamp("created_at").toInstant()));
    }
}
