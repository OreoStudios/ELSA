package fr.oreostudios.elsa.personality;

public record PersonalityProfile(double openness, double conscientiousness,
    double extraversion, double agreeableness, double emotionalStability) {
    public PersonalityProfile {
        for (double value : new double[]{openness, conscientiousness,
            extraversion, agreeableness, emotionalStability}) {
            if (!Double.isFinite(value) || value < 0 || value > 1) {
                throw new IllegalArgumentException("Invalid personality trait");
            }
        }
    }

    public static PersonalityProfile neutral() {
        return new PersonalityProfile(0.5, 0.5, 0.5, 0.5, 0.5);
    }
}
