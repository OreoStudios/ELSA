package fr.oreostudios.elsa.social;

import java.util.UUID;

public record RelationshipProfile(UUID person, double familiarity, double trust,
    double friendship, double affection, double attraction, double concern,
    double perceivedSafety, double jealousy) {
    public RelationshipProfile {
        if (person == null) throw new IllegalArgumentException("Missing person");
        for (double v : new double[]{familiarity, trust, friendship, affection,
            attraction, concern, perceivedSafety, jealousy}) {
            if (!Double.isFinite(v) || v < 0 || v > 1)
                throw new IllegalArgumentException("Invalid relationship dimension");
        }
    }

    public static RelationshipProfile initial(UUID person) {
        return new RelationshipProfile(person, 0, 0, 0, 0, 0, 0, 0, 0);
    }
}
