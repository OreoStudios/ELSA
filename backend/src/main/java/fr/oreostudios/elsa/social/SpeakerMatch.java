package fr.oreostudios.elsa.social;

import java.util.UUID;

public record SpeakerMatch(UUID personId, double similarity) {
    public boolean recognized() {
        return personId != null;
    }
}
