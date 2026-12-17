package fr.oreostudios.elsa.attention;

import java.time.Instant;
import java.util.UUID;

public record Stimulus(UUID id, String description, double salience,
                       Instant observedAt) {
    public Stimulus {
        if (id == null || observedAt == null || description == null
            || description.isBlank() || description.length() > 4096
            || !Double.isFinite(salience) || salience < 0 || salience > 1) {
            throw new IllegalArgumentException("Invalid stimulus");
        }
    }
}
