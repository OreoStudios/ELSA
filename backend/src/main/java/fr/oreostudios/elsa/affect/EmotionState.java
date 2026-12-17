package fr.oreostudios.elsa.affect;

import java.time.Instant;

public record EmotionState(EmotionType type, double intensity,
                           double confidence, String trigger,
                           String target, Instant updatedAt) {
    public EmotionState {
        if (type == null || updatedAt == null || trigger == null
            || !Double.isFinite(intensity) || intensity < 0 || intensity > 1
            || !Double.isFinite(confidence) || confidence < 0 || confidence > 1) {
            throw new IllegalArgumentException("Invalid emotion state");
        }
    }
}
