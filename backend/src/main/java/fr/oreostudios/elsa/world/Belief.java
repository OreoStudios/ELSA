package fr.oreostudios.elsa.world;

import java.time.Instant;
import java.util.UUID;

public record Belief(UUID id, String subject, String predicate,
                     String object, String provenance, double confidence,
                     Instant observedAt) {}
