package fr.oreostudios.elsa.social;

import java.util.UUID;
import java.util.Map;

public final class SpeakerRecognitionEngine {
    public SpeakerMatch match(double[] query, Map<UUID, double[]> candidates,
                              double threshold, double margin) {
        validate(query);
        if (!Double.isFinite(threshold) || threshold < 0 || threshold > 1
            || !Double.isFinite(margin) || margin <= 0 || margin > 1
            || candidates.size() > 1000) {
            throw new IllegalArgumentException("Invalid matching configuration");
        }
        UUID best = null;
        double first = -1, second = -1;
        for (var entry : candidates.entrySet()) {
            var vector = entry.getValue();
            validate(vector);
            if (query.length != vector.length || entry.getKey() == null)
                throw new IllegalArgumentException("Invalid candidate");
            double score = cosine(query, vector);
            if (score > first) {
                second = first;
                first = score;
                best = entry.getKey();
            } else if (score > second) second = score;
        }
        return new SpeakerMatch(first >= threshold && first - second >= margin
            ? best : null, first);
    }

    private void validate(double[] vector) {
        if (vector == null || vector.length != 192)
            throw new IllegalArgumentException("Expected 192 dimensions");
        double norm = 0;
        for (double v : vector) {
            if (!Double.isFinite(v) || Math.abs(v) > 1e6)
                throw new IllegalArgumentException("Invalid embedding");
            norm += v * v;
        }
        if (norm < 1e-12) throw new IllegalArgumentException("Empty embedding");
    }

    private double cosine(double[] a, double[] b) {
        double dot = 0, aa = 0, bb = 0;
        for (int i = 0; i < a.length; i++) {
            dot += a[i] * b[i]; aa += a[i] * a[i]; bb += b[i] * b[i];
        }
        return Math.max(-1, Math.min(1, dot / Math.sqrt(aa * bb)));
    }
}
