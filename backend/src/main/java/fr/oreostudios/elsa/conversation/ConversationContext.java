package fr.oreostudios.elsa.conversation;

public record ConversationContext(boolean stopped, boolean privateMode,
    boolean participationAllowed, boolean someoneSpeaking,
    boolean directlyAddressed, boolean adultRomanticOptIn,
    long silenceMillis, long sinceLastInitiativeMillis) {
    public ConversationContext {
        if (silenceMillis < 0 || sinceLastInitiativeMillis < 0)
            throw new IllegalArgumentException("Invalid conversation timing");
    }
}
