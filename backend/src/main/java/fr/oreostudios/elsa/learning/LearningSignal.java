package fr.oreostudios.elsa.learning;

import java.util.UUID;

public record LearningSignal(UUID experienceId, double predictionError,
                             double surprise, double proposedReward) {}
