package fr.oreostudios.elsa.personality;

public final class PersonalityEngine {
    private PersonalityProfile profile = PersonalityProfile.neutral();

    public synchronized PersonalityProfile snapshot() {
        return profile;
    }

    public synchronized void learn(PersonalityProfile evidence, double confidence) {
        if (!Double.isFinite(confidence) || confidence < 0 || confidence > 1) {
            throw new IllegalArgumentException("Invalid confidence");
        }
        double rate = 0.005 * confidence;
        profile = new PersonalityProfile(
            move(profile.openness(), evidence.openness(), rate),
            move(profile.conscientiousness(), evidence.conscientiousness(), rate),
            move(profile.extraversion(), evidence.extraversion(), rate),
            move(profile.agreeableness(), evidence.agreeableness(), rate),
            move(profile.emotionalStability(), evidence.emotionalStability(), rate));
    }

    private double move(double current, double evidence, double rate) {
        return current + (evidence - current) * rate;
    }
}
