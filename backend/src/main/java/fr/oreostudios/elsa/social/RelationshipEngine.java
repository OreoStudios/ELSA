package fr.oreostudios.elsa.social;

public final class RelationshipEngine {
    public RelationshipProfile learn(RelationshipProfile current,
        RelationshipProfile evidence, double confidence, boolean romanticEligible) {
        if (!current.person().equals(evidence.person()) || !Double.isFinite(confidence)
            || confidence < 0 || confidence > 1)
            throw new IllegalArgumentException("Invalid relationship evidence");
        double rate = 0.02 * confidence;
        return new RelationshipProfile(current.person(),
            move(current.familiarity(), evidence.familiarity(), rate),
            move(current.trust(), evidence.trust(), rate),
            move(current.friendship(), evidence.friendship(), rate),
            move(current.affection(), evidence.affection(), rate),
            romanticEligible ? move(current.attraction(), evidence.attraction(), rate) : 0,
            move(current.concern(), evidence.concern(), rate),
            move(current.perceivedSafety(), evidence.perceivedSafety(), rate),
            move(current.jealousy(), evidence.jealousy(), rate));
    }

    private double move(double current, double evidence, double rate) {
        return current + (evidence - current) * rate;
    }
}
