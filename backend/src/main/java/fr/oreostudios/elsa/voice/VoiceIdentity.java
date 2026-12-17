package fr.oreostudios.elsa.voice;

public record VoiceIdentity(String provider, String voice, String language) {
    public static VoiceIdentity defaultFrench() {
        return new VoiceIdentity("kokoro", "ff_siwis", "fr");
    }
}
