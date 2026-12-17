package fr.oreostudios.elsa.affect;

public record AffectVector(double valence, double arousal, double dominance) {
    public AffectVector {
        for (double value : new double[]{valence, arousal, dominance}) {
            if (!Double.isFinite(value) || value < -1 || value > 1) {
                throw new IllegalArgumentException("Invalid PAD dimension");
            }
        }
    }

    public AffectVector blend(AffectVector other, double weight) {
        if (!Double.isFinite(weight) || weight < 0 || weight > 1) {
            throw new IllegalArgumentException("Invalid blend weight");
        }
        return new AffectVector(valence * (1 - weight) + other.valence * weight,
            arousal * (1 - weight) + other.arousal * weight,
            dominance * (1 - weight) + other.dominance * weight);
    }
}
