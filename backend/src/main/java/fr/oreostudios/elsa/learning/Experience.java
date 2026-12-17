package fr.oreostudios.elsa.learning;

import java.time.Instant;
import java.util.UUID;

public record Experience(UUID id, String expectation, String outcome,
                         double expectedReward, double observedReward,
                         double confidence, Instant occurredAt) {
    public Experience {
        if (id == null || occurredAt == null || expectation == null
            || outcome == null || expectation.isBlank() || outcome.isBlank()
            || expectation.length() > 4096 || outcome.length() > 4096) {
            throw new IllegalArgumentException("Invalid experience");
        }
        for (double value : new double[]{expectedReward, observedReward, confidence}) {
            if (!Double.isFinite(value) || value < 0 || value > 1) {
                throw new IllegalArgumentException("Invalid experience score");
            }
        }
    }
}
