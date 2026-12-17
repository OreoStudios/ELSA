# ELSA implementation roadmap

Architecture review precedes implementation. Each phase is a separate reviewable PR (split if needed); do not merge failing CI. Small focused commits, ideally <=50 changed source lines where practical; documentation and generated files may need exceptions. No invented test results.

| Phase | Deliverable | Acceptance gate |
|---|---|---|
| 01 | Maven/Java/Spring Modulith skeleton, CI, Compose, ADRs | clean build, module verification, reproducible startup |
| 02 | Identity, consent, device security, Flyway, event contracts | restart preserves UUID; revoke and stop tests |
| 03 | Ollama and embeddings adapters, text conversation | local CPU inference, schema validation, timeout handling |
| 04 | Working, episodic, semantic and procedural memory; world model | provenance, retrieval, deletion, restart and contradiction tests |
| 05 | Affect, mood, personality and preferences | bounded deterministic updates, decay, no preset attachment |
| 06 | Attention, goals, curiosity, cognitive loop and action policy | idle budget, safe cancellation, unauthorized actions denied |
| 07 | Learning, reflection, consolidation and lifecycle | reproducible experience updates, no fabricated facts, rollback |
| 08 | Audio worker: VAD, ASR, streaming and echo handling | French speech fixtures, CPU latency and overload tests |
| 09 | Emotional voice engine and Kokoro provider | stable identity, intelligibility, safe DSP, interruptible playback |
| 10 | Social identity, consented speaker recognition and diarization | unknown rejection, multi-speaker tests, revocation |
| 11 | Social graph, conversation targeting, turn-taking and spontaneous speech | natural gaps, ambiguity handling, stop and privacy tests |
| 12 | Android application and authenticated streaming | foreground service, visible capture, offline/reconnect, battery tests |
| 13 | Observatory, privacy tooling and operational hardening | export/delete, audit, backup restore, security and soak tests |
| 14 | Integrated CPU-only beta | measured latency, RAM, 24-hour soak, consented multi-person trials |
| 15 | Robot simulation and optional physical embodiment | stable identity, capability gate, watchdog and emergency stop |

## Releases
- 0.1: text-based persistent cognitive agent (01–04).
- 0.2: adaptive synthetic affect and autonomous cognitive loop (05–07).
- 0.3: voice and social interactions (08–11).
- 0.4: Android companion and observatory (12–13).
- 1.0 experimental: validated CPU-only integrated beta (14).
- 2.0 research: optional robot embodiment (15).

## Definition of done
Every PR has scope, tests, migration/rollback notes where relevant, documentation and green CI. No phase is complete solely because classes exist. Model and dependency versions must be pinned and license-reviewed. Use synthetic fixtures or explicit participant consent. No real-world continuous capture before privacy controls pass. No physical motion before independent safety validation.

## First implementation PR
Create repository structure, Maven wrapper, Spring Boot application and empty verified Modulith boundaries, CI, local Compose and initial ADRs. Do not implement cognitive algorithms in this PR. Select compatible stable versions after checking official release matrices. Establish a CPU benchmark profile and document hardware assumptions.
