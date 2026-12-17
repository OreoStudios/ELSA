package fr.oreostudios.elsa.voice;

public record VoicePlan(double speed, double pitchSemitones,
                        double gainDb, int pauseMillis) {
    public VoicePlan {
        if (!Double.isFinite(speed) || speed < 0.75 || speed > 1.25
            || !Double.isFinite(pitchSemitones) || Math.abs(pitchSemitones) > 2
            || !Double.isFinite(gainDb) || Math.abs(gainDb) > 6
            || pauseMillis < 0 || pauseMillis > 1000) {
            throw new IllegalArgumentException("Invalid voice plan");
        }
    }
}
