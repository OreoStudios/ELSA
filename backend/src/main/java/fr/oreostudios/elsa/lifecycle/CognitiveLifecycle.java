package fr.oreostudios.elsa.lifecycle;

public final class CognitiveLifecycle {
    private CognitivePhase phase = CognitivePhase.IDLE;

    public synchronized CognitivePhase phase() {
        return phase;
    }

    public synchronized void transition(CognitivePhase next) {
        if (next == null) throw new IllegalArgumentException("Missing phase");
        if (phase == CognitivePhase.STOPPED) {
            throw new IllegalStateException("Lifecycle stopped");
        }
        phase = next;
    }

    public synchronized void stop() {
        phase = CognitivePhase.STOPPED;
    }
}
