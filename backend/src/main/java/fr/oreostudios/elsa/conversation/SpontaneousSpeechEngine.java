package fr.oreostudios.elsa.conversation;

import java.util.Optional;

public final class SpontaneousSpeechEngine {
    private final TurnTakingEngine turns = new TurnTakingEngine();

    public Optional<InitiativeKind> propose(ConversationContext context,
        double curiosity, double socialInterest, double concern) {
        for (double v : new double[]{curiosity, socialInterest, concern}) {
            if (!Double.isFinite(v) || v < 0 || v > 1)
                throw new IllegalArgumentException("Invalid initiative score");
        }
        InitiativeKind kind;
        if (context.directlyAddressed()) kind = InitiativeKind.ANSWER;
        else if (concern >= 0.8) kind = InitiativeKind.SUPPORT;
        else if (curiosity >= 0.75) kind = InitiativeKind.QUESTION;
        else if (socialInterest >= 0.75) kind = InitiativeKind.SOCIAL_COMMENT;
        else return Optional.empty();
        return turns.maySpeak(context, kind) ? Optional.of(kind) : Optional.empty();
    }
}
