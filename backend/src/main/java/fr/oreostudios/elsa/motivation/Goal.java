package fr.oreostudios.elsa.motivation;

import java.time.Instant;
import java.util.UUID;

public record Goal(UUID id, Drive drive, String description,
                   double priority, Instant createdAt) {
    public Goal {
        if (id == null || drive == null || createdAt == null
            || description == null || description.isBlank()
            || description.length() > 4096 || !Double.isFinite(priority)
            || priority < 0 || priority > 1) {
            throw new IllegalArgumentException("Invalid goal");
        }
    }
}
