package fr.oreostudios.elsa.learning;

import java.util.Comparator;
import java.util.List;

public final class ConsolidationEngine {
    public List<Experience> select(List<Experience> experiences, int limit) {
        if (limit < 1 || limit > 100 || experiences.size() > 1000) {
            throw new IllegalArgumentException("Invalid consolidation batch");
        }
        return experiences.stream().filter(e -> e.confidence() >= 0.5)
            .sorted(Comparator.comparingDouble(this::priority).reversed()
                .thenComparing(Experience::id))
            .limit(limit).toList();
    }

    private double priority(Experience e) {
        return e.confidence() * Math.abs(e.observedReward() - e.expectedReward());
    }
}
