CREATE TABLE elsa_identity (
    singleton boolean PRIMARY KEY CHECK (singleton),
    id uuid NOT NULL UNIQUE,
    name text NOT NULL,
    created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE consent_state (
    subject_id uuid NOT NULL,
    scope text NOT NULL CHECK (scope IN
        ('AMBIENT_AUDIO', 'SPEAKER_RECOGNITION', 'MEMORY_RETENTION')),
    granted boolean NOT NULL DEFAULT false,
    updated_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (subject_id, scope)
);
