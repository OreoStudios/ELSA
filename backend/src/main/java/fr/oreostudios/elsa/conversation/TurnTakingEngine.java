package fr.oreostudios.elsa.conversation;

public final class TurnTakingEngine {
    public boolean maySpeak(ConversationContext context, InitiativeKind kind) {
        if (kind == null || context.stopped() || context.privateMode()
            || !context.participationAllowed() || context.someoneSpeaking()) return false;
        if (kind == InitiativeKind.ROMANTIC && !context.adultRomanticOptIn()) return false;
        if (context.silenceMillis() < 700) return false;
        if (kind == InitiativeKind.ANSWER) return context.directlyAddressed();
        return context.sinceLastInitiativeMillis() >= 30000;
    }
}
