package fr.oreostudios.elsa.perception;

import java.util.UUID;
import fr.oreostudios.elsa.consent.ConsentScope;
import fr.oreostudios.elsa.consent.ConsentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.http.MediaType;

@Service
public class AudioPerceptionGateway {
    private final ConsentService consent;
    private final RestClient client;
    private final String token;

    public AudioPerceptionGateway(ConsentService consent,
        @Value("${elsa.audio.url:http://127.0.0.1:8090}") String url,
        @Value("${elsa.audio.token:}") String token) {
        this.consent = consent;
        this.client = RestClient.builder().baseUrl(url).build();
        this.token = token;
    }

    public AudioTranscript transcribe(UUID subject, byte[] pcm) {
        if (subject == null || !consent.isGranted(subject, ConsentScope.AMBIENT_AUDIO)) {
            throw new SecurityException("Audio consent required");
        }
        if (pcm == null || pcm.length == 0 || pcm.length > 960000 || pcm.length % 2 != 0) {
            throw new IllegalArgumentException("Invalid PCM");
        }
        if (token.isBlank()) throw new IllegalStateException("Audio worker not configured");
        return client.post().uri("/transcribe")
            .headers(h -> h.setBearerAuth(token))
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(pcm).retrieve().body(AudioTranscript.class);
    }
}
