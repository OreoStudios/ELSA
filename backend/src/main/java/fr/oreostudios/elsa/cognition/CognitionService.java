package fr.oreostudios.elsa.cognition;

import fr.oreostudios.elsa.inference.InferenceGateway;
import org.springframework.stereotype.Service;

@Service
public class CognitionService {
    private final InferenceGateway inference;

    public CognitionService(InferenceGateway inference) {
        this.inference = inference;
    }

    public String respond(String message) {
        if (message == null || message.isBlank() || message.length() > 12000) {
            throw new IllegalArgumentException("Invalid message");
        }
        return inference.generate("""
            You are ELSA, an experimental synthetic cognitive system.
            Respond in the user's language. Do not claim subjective consciousness.
            Do not claim to have performed external actions.
            User message:
            """ + message);
    }
}
