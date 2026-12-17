package fr.oreostudios.elsa.action;

public final class ActionPolicy {
    public boolean permits(ActionKind kind, boolean stopped) {
        if (stopped || kind == null) return false;
        return switch (kind) {
            case INTERNAL_REFLECTION, INTERNAL_REST -> true;
            case SPEAK, NETWORK, DEVICE_CONTROL -> false;
        };
    }
}
