package fr.oreostudios.elsa.social;

import java.util.UUID;

public record PersonIdentity(UUID id, String displayName) {
    public PersonIdentity {
        if (id == null || displayName == null || displayName.isBlank()
            || displayName.length() > 120) {
            throw new IllegalArgumentException("Invalid person");
        }
    }
}
