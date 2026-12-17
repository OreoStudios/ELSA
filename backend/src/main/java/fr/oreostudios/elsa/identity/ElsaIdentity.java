package fr.oreostudios.elsa.identity;

import java.time.Instant;
import java.util.UUID;

public record ElsaIdentity(UUID id, String name, Instant createdAt) {}
