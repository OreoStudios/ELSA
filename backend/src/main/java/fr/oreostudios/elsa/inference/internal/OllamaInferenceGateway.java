package fr.oreostudios.elsa.inference.internal;

import fr.oreostudios.elsa.inference.InferenceGateway;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Component;

@Component
class OllamaInferenceGateway implements InferenceGateway {
    private final ChatModel model;

    OllamaInferenceGateway(ChatModel model) {
        this.model = model;
    }

    @Override
    public String generate(String prompt) {
        if (prompt == null || prompt.isBlank() || prompt.length() > 16000) {
            throw new IllegalArgumentException("Invalid inference prompt");
        }
        String answer = model.call(prompt);
        if (answer == null || answer.isBlank()) {
            throw new IllegalStateException("Model returned no answer");
        }
        return answer;
    }
}
