# ELSA — Emergent Learning and Synthetic Affect

Status: proposed architecture, not implemented. CPU-first, local-first, Android-first, French-first, multilingual-ready. ELSA is an experimental cognitive agent with simulated affect, not evidence of consciousness or subjective feelings.

## 1. System boundaries
A Java 25 modular monolith (Spring Boot, Spring Modulith, Spring AI, Maven) owns identity, cognition, decisions and persistence. Python workers expose bounded inference APIs for audio; Ollama hosts replaceable local language and embedding models. PostgreSQL + pgvector is the source of truth. Android is a sensor/actuator client, not the cognitive authority. Future robot clients use the same identity and authenticated device protocol. No paid API or GPU required for the baseline; performance is subject to benchmarking.

```mermaid
flowchart TD
 A[Android client] <--> G[Authenticated gateway]
 R[Future robot client] <--> G
 G --> P[Perception]
 P --> C[Cognitive coordinator]
 C <--> M[Memory and world model]
 C <--> E[Affect and personality]
 C <--> S[Social and attention]
 C <--> L[Goals and learning]
 C <--> O[Ollama adapter]
 C --> D[Decision and policy gate]
 D --> V[Emotional voice engine]
 V --> T[Kokoro and audio DSP]
 T --> G
 D --> X[Authorized action adapters]
 M <--> DB[(PostgreSQL pgvector)]
```

## 2. Repository layout
- backend/ — Maven application, package fr.oreostudios.elsa
- audio-worker/ — Python inference service, locked dependencies and model manifest
- android/ — Kotlin, Compose, Gradle, foreground microphone service
- contracts/ — OpenAPI, event and audio protocol schemas
- deployment/ — Compose, health checks, resource limits, backup scripts
- docs/ — ADRs, privacy, threat model, benchmarks and operational runbooks
- robotics/ — future simulator and ROS 2 adapter; no hardware dependency in MVP

## 3. Application modules
Each top-level Java package is a Modulith module with public API/events and internal domain, application, persistence and adapter packages as needed. No cross-module repository access, no cyclic dependencies. Verify with ApplicationModules.verify and module integration tests.

| Module | Responsibility / principal types |
|---|---|
| identity | AgentIdentity, IdentitySnapshot, DeviceRegistry; stable UUID and versioned self-model |
| consent | ConsentService, CapturePolicy, RevocationService; independent authority |
| gateway | AudioSession, DeviceGateway, SessionAuthenticator; transport and backpressure |
| perception | PerceptionEngine, SpeechSegment, PerceptionEvent; timestamped uncertain observations |
| attention | AttentionEngine, SalienceScorer, WorkingContext; bounded active context |
| cognition | CognitiveLoop, ReasoningEngine, CognitiveState, ContextAssembler; orchestrates public module APIs |
| affect | EmotionEngine, AppraisalEngine, MoodState, EmotionVector; synthetic state |
| personality | PersonalityEngine, TraitVector, PreferenceModel; slow bounded evolution |
| memory | MemoryEngine, EpisodicMemory, SemanticMemory, ProceduralMemory, MemoryRetriever, ConsolidationEngine |
| world | WorldModel, Belief, BeliefRevisionEngine; evidence and uncertainty |
| social | SocialAwarenessEngine, PersonIntroductionEngine, SocialGraphEngine, RelationshipEvolutionEngine |
| conversation | ConversationTargetDetector, TurnTakingEngine, InterruptionDecisionEngine, SpontaneousSpeechEngine |
| motivation | CuriosityEngine, GoalEngine, IntrinsicMotivationEngine, GoalPlanner |
| learning | ExperienceEvaluator, ReflectionEngine, LearningEngine, SkillRegistry |
| inference | LanguageModelPort, EmbeddingPort, OllamaAdapter, StructuredOutputValidator |
| action | ActionProposal, ActionPolicy, ActionExecutor, ApprovalService; deny by default |
| voice | EmotionalVoiceEngine, VoiceIdentity, EmotionBlendingEngine, ProsodyEngine, VoiceProvider |
| lifecycle | CognitiveScheduler, RestCycle, SnapshotService, RecoveryService |
| observatory | Read-only state views, audit and metrics; no hidden personality editing |

Dependencies flow from gateway to perception and from cognition to domain APIs; domain modules emit events, never call cognition. Action calls consent/policy before adapters. Voice consumes approved speech and affect snapshots. Infrastructure is behind ports. Shared kernel contains only IDs, timestamps and event envelope.

## 4. Cognitive runtime
Event-driven single logical writer per agent, bounded queue and priority for stop/privacy events. A turn: observe -> assess confidence and consent -> retrieve relevant memories -> update world/attention -> appraise affect -> propose goals/actions -> validate -> execute -> record outcome -> learn. Idle ticks are cheap Java calculations; invoke LLM only for meaningful events. Use injectable clock, deterministic seeded simulation and optimistic version checks. Never hold a database transaction during inference. On timeout, remain silent or provide a brief explicit fallback; no invented memory.

Affect uses bounded valence/arousal/dominance plus discrete appraisal dimensions, decay toward baseline, context-dependent intensity and separate mood. Personality starts with neutral configurable priors and slow Big Five-style updates from repeated evidence; no preset affection for owner. Preferences and goals retain provenance, confidence and revision history. BDI-style goals have priority, expiry, prerequisites, budget and stop conditions. Goal scoring combines relevance, curiosity, feasibility and social cost; policy is a hard gate, not a weighted preference. No autonomous self-modification, permission escalation or unreviewed weight training.

## 5. Memory and learning
Working memory is bounded and transient. Episodic memory stores permitted events and outcomes; semantic memory stores evidence-backed beliefs; procedural memory stores reviewed skills and strategies. Retrieval combines vector similarity, recency, relevance and authorization. Reflection produces candidate summaries and preference updates, not automatic facts. Contradictions preserve sources and lower confidence. Consolidation runs on an idle budget and is restartable. Learning is initially state/memory adaptation, not model retraining; optional offline training requires separate evaluation and approval.

## 6. Social interaction
Distinguish diarization (who spoke when) from identification (who is known). Silero VAD -> segmentation -> faster-whisper INT8 -> optional diarization -> consented speaker embeddings (ECAPA-TDNN) -> context. Unknown or ambiguous speakers stay unknown; ask confirmation rather than force a match. Enrollment requires explicit consent, multiple samples and calibrated thresholds; voice is never authentication. PersonIntroductionEngine creates a person record only with permission. Social graph stores self-reported relationships, consented shared memories and uncertain interaction preferences. Relationship updates derive from observed interactions, never assume inner feelings or sensitive traits. No pressure, jealousy manipulation, exclusivity or unsolicited romantic escalation; respect boundaries and age-appropriate interaction.

ConversationTargetDetector combines explicit address, dialogue context, speaker turns and confidence. TurnTakingEngine tracks silence, overlap, playback and interruption. SpontaneousSpeechEngine proposes speech when relevant, permitted and socially appropriate; wait for natural gaps by default, allow urgent interruption only under defined policy. User/participant stop overrides all. Barge-in cancels playback; echo cancellation prevents self-trigger loops. No claim of perfect identification or intent detection.

## 7. Emotional voice
Own Java engine maps affect + intent + relationship context to a bounded VoicePlan: rate, pitch shift, gain, pause distribution, emphasis and style. VoiceIdentity fixes a versioned voice profile (initial candidate Kokoro ff_siwis). EmotionalVoiceMapper, EmotionBlendingEngine, SpeechRhythmEngine, PauseEngine, IntonationEngine and AudioProcessingEngine produce a plan; KokoroVoiceProvider synthesizes segments; FFmpeg applies supported DSP with clipping prevention and loudness normalization. Happy: lively; affectionate: warm; sad: slower; angry: firm without excessive loudness; tired: calm; shy: hesitant; fearful: experimental. Kokoro lacks comprehensive native emotion controls; whisper, laughter, sobbing and expressive intonation are research features, not guaranteed. Keep provider replaceable; no voice cloning without permission.

## 8. Persistence and contracts
Tables: agent_identity, state_snapshot, affect_state, personality_state, preference, goal, belief, memory_episode, memory_fact, memory_embedding, skill, person, consent_grant, speaker_template, relationship, interaction, device, action_audit, event_publication. UUID keys, UTC timestamps, version columns, foreign keys, retention and provenance. Embedding dimensions/model version recorded; reindex on model change. Encrypt biometric templates separately; never log raw audio or templates. Flyway owns schema. Modulith event publication registry supports retry; consumers idempotent by event ID. Event envelope: id, type, schemaVersion, agentId, occurredAt, correlationId, causationId, consentScope, payload. Events include PerceptionObserved, AffectUpdated, MemoryCommitted, GoalProposed, SpeechRequested, ActionCompleted, ConsentRevoked. Sensitive payloads referenced rather than copied.

## 9. Client and transport
REST for enrollment, consent, device pairing, settings, state summaries and deletion. Authenticated WSS for session control, sequenced audio frames, transcripts where permitted, speech chunks, cancel and acknowledgments. Version contracts; bounded frame size, sequence gaps, reconnect and backpressure. Android foreground service started by user with visible notification and stop action; local VAD, AudioRecord, AudioTrack, echo cancellation where available, encrypted credentials in Keystore. OS restrictions, battery and microphone contention mean uninterrupted 24/7 capture is not guaranteed. Offline mode stops remote streaming; no silent backlog of private recordings. Text mode works without microphone.

## 10. Privacy and security
Capture off by default; explicit session activation and visible indicator. Ambient conversation mode only with informed participants' agreement; pause when consent is uncertain or withdrawn. Private mode stops microphone and transmission, clears transient buffers and cancels pending capture. No covert recording, passive biometric enrollment or identification of strangers. Raw audio transient by default; retention opt-in, scoped and time-limited. Export/delete and revoke propagate to embeddings, summaries, indexes and backups according to documented retention. TLS, scoped device tokens, rotation, least privilege, encrypted backups, rate limits and redacted logs. Treat speech, retrieved text and LLM output as untrusted data; validate structured output, no direct shell or arbitrary network access. External actions require explicit grants; sensitive actions require confirmation. Emergency stop always available.

## 11. Deployment and verification
Compose services: backend, postgres, ollama, audio-worker; internal network, persistent volumes, no public model endpoints, CPU/memory limits, health checks. Start with quantized 4B model, small/base ASR INT8 and Kokoro; benchmark alternatives on actual CPU. 16–32 GB available RAM is a planning target, not a measured requirement. Limit concurrent inference, prioritize live speech, defer consolidation, monitor queue latency and RSS. Pin compatible dependency versions and model checksums after license and hardware review. CI: Maven verify, Modulith boundaries, Testcontainers, Python tests, Android lint/tests, contract checks, dependency/security scan. Synthetic or consented fixtures only. Measure end-of-turn latency, real-time factor, diarization error, false speaker matches, false interruptions, memory retrieval accuracy, consent revocation and restart recovery. Provisional targets: p95 first audio under 3s on reference hardware, no unauthorized actions in test suite; revise based on benchmarks.

## 12. Embodiment
Stable agent UUID and server-side memories survive client replacement. Robot adapter exposes capabilities, sensor observations and bounded action intents through ROS 2 bridge. Start in simulation; separate real-time motor controller, physical emergency stop, collision avoidance, joint/velocity limits and watchdog. LLM never drives motors directly. Transfer identity through authenticated pairing, not copying biometric data to robot. Physical actuation remains disabled until independent safety tests pass.

## 13. Open decisions
Actual CPU/RAM, Android device and OS, dependency compatibility, model licenses, retention durations, latency budgets, biometric thresholds and future robot hardware require validation. This is a design baseline, not a claim of implemented functionality.
