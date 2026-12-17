package fr.oreostudios.elsa.affect;

import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EmotionEngine {
    private record Key(EmotionType type, String target) {}
    private final Map<Key, EmotionState> states = new HashMap<>();

    public synchronized void appraise(EmotionState state) {
        var key = new Key(state.type(), state.target());
        var previous = states.get(key);
        if (previous != null && state.updatedAt().isBefore(previous.updatedAt())) {
            throw new IllegalArgumentException("Stale appraisal");
        }
        if (previous == null && states.size() >= 512) {
            throw new IllegalStateException("Emotion capacity reached");
        }
        states.put(key, state);
    }

    public synchronized List<EmotionState> snapshot(Instant now) {
        return states.values().stream().map(state -> decay(state, now))
            .filter(state -> state.intensity() >= 0.001).toList();
    }

    public synchronized void prune(Instant now) {
        states.values().removeIf(state -> decay(state, now).intensity() < 0.001);
    }

    private EmotionState decay(EmotionState state, Instant now) {
        double seconds = Math.max(0, Duration.between(state.updatedAt(), now).toSeconds());
        double intensity = state.intensity() * Math.pow(0.5, seconds / 1800.0);
        return new EmotionState(state.type(), intensity, state.confidence(),
            state.trigger(), state.target(), state.updatedAt());
    }
}
