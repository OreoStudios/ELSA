package fr.oreostudios.elsa.motivation;

import java.time.Instant;
import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public final class MotivationEngine {
    public Optional<Goal> propose(Map<Drive, Double> drives, Instant now) {
        drives.forEach((drive, value) -> {
            if (drive == null || value == null || !Double.isFinite(value)
                || value < 0 || value > 1) {
                throw new IllegalArgumentException("Invalid drive");
            }
        });
        return drives.entrySet().stream().filter(e -> e.getValue() >= 0.6)
            .max(Comparator.<Map.Entry<Drive, Double>>comparingDouble(Map.Entry::getValue)
                .thenComparing(e -> e.getKey().name()))
            .map(e -> new Goal(UUID.randomUUID(), e.getKey(),
                description(e.getKey()), e.getValue(), now));
    }

    private String description(Drive drive) {
        return switch (drive) {
            case CURIOSITY -> "Explore an unresolved question";
            case LEARNING -> "Review available learning evidence";
            case REFLECTION -> "Reflect on recent experiences";
            case SOCIAL_CONNECTION -> "Consider a respectful social initiative";
            case REST -> "Reduce cognitive activity";
            case COHERENCE -> "Review conflicting beliefs";
            case CARE -> "Consider an appropriate supportive response";
            case CREATIVITY -> "Explore a creative idea";
        };
    }
}
