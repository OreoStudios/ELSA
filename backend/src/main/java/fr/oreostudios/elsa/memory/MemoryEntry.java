package fr.oreostudios.elsa.memory;

import java.time.Instant;
import java.util.UUID;

public record MemoryEntry(UUID id, MemoryKind kind, String content,
                          String provenance, double confidence, Instant createdAt) {}
