package fr.oreostudios.elsa.voice;

import fr.oreostudios.elsa.affect.EmotionState;
import java.util.List;

public final class EmotionalVoiceEngine {
    public VoicePlan plan(List<EmotionState> emotions) {
        double speed = 0, pitch = 0, gain = 0, pause = 0, total = 0;
        for (var emotion : emotions) {
            double weight = emotion.intensity() * emotion.confidence();
            var target = switch (emotion.type()) {
                case JOY, AMUSEMENT, EXCITEMENT -> new VoicePlan(1.15, 1.5, 2, 80);
                case LOVE, AFFECTION, TENDERNESS -> new VoicePlan(0.92, 0.3, -2, 220);
                case SADNESS, GRIEF, MELANCHOLY -> new VoicePlan(0.8, -1, -3, 400);
                case ANGER, IRRITATION, FRUSTRATION -> new VoicePlan(1.1, -0.5, 3, 100);
                case FEAR, ANXIETY -> new VoicePlan(1.12, 1, -1, 180);
                case EMBARRASSMENT, INSECURITY -> new VoicePlan(0.9, 0.5, -2, 350);
                case SERENITY, RELIEF, SAFETY -> new VoicePlan(0.9, -0.3, -1, 250);
                default -> new VoicePlan(1, 0, 0, 120);
            };
            speed += (target.speed() - 1) * weight;
            pitch += target.pitchSemitones() * weight;
            gain += target.gainDb() * weight;
            pause += (target.pauseMillis() - 120) * weight;
            total += weight;
        }
        double divisor = Math.max(1, total);
        return new VoicePlan(1 + speed / divisor, pitch / divisor,
            gain / divisor, (int) Math.round(120 + pause / divisor));
    }
}
