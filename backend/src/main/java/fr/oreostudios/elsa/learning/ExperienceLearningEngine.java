package fr.oreostudios.elsa.learning;

public final class ExperienceLearningEngine {
    public LearningSignal evaluate(Experience experience) {
        double error = experience.observedReward() - experience.expectedReward();
        double adjustment = 0.1 * experience.confidence() * error;
        return new LearningSignal(experience.id(), error, Math.abs(error),
            experience.expectedReward() + adjustment);
    }
}
