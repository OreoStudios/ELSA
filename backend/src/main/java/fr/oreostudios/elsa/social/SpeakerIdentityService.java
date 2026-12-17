package fr.oreostudios.elsa.social;

import fr.oreostudios.elsa.consent.ConsentScope;
import fr.oreostudios.elsa.consent.ConsentService;
import java.util.Map;
import java.util.UUID;
import java.util.HashMap;
import org.springframework.stereotype.Service;

@Service
public class SpeakerIdentityService {
    private final ConsentService consent;
    private final SpeakerRecognitionEngine engine = new SpeakerRecognitionEngine();
    private final Map<UUID, double[]> templates = new HashMap<>();

    public SpeakerIdentityService(ConsentService consent) {
        this.consent = consent;
    }

    public synchronized void enroll(UUID person, double[] embedding) {
        if (person == null || !consent.isGranted(person, ConsentScope.SPEAKER_RECOGNITION))
            throw new SecurityException("Speaker consent required");
        engine.match(embedding, Map.of(), 0.8, 0.1);
        if (!templates.containsKey(person) && templates.size() >= 1000)
            throw new IllegalStateException("Template capacity reached");
        templates.put(person, embedding.clone());
    }

    public synchronized void forget(UUID person) {
        var removed = templates.remove(person);
        if (removed != null) java.util.Arrays.fill(removed, 0);
    }

    public synchronized SpeakerMatch identify(double[] embedding, boolean captureAuthorized) {
        if (!captureAuthorized) throw new SecurityException("Capture consent required");
        for (var person : java.util.List.copyOf(templates.keySet())) {
            if (!consent.isGranted(person, ConsentScope.SPEAKER_RECOGNITION)) forget(person);
        }
        return engine.match(embedding, templates, 0.8, 0.1);
    }
}
