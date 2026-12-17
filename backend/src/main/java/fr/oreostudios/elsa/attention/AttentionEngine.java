package fr.oreostudios.elsa.attention;

import java.time.Instant;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public final class AttentionEngine {
    public Optional<Stimulus> select(List<Stimulus> candidates, Instant now) {
        if (candidates.size() > 256) {
            throw new IllegalArgumentException("Too many stimuli");
        }
        return candidates.stream()
            .filter(s -> !s.observedAt().isAfter(now))
            .filter(s -> Duration.between(s.observedAt(), now).toSeconds() < 300)
            .max(Comparator.comparingDouble((Stimulus s) -> score(s, now))
                .thenComparing(Stimulus::id));
    }

    private double score(Stimulus stimulus, Instant now) {
        long age = Duration.between(stimulus.observedAt(), now).toSeconds();
        return stimulus.salience() * Math.pow(0.5, age / 60.0);
    }
}
