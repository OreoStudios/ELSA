CREATE TABLE memory_entry (
    id uuid PRIMARY KEY,
    kind text NOT NULL CHECK (kind IN
        ('EPISODIC', 'SEMANTIC', 'PROCEDURAL', 'AUTOBIOGRAPHICAL')),
    content text NOT NULL,
    provenance text NOT NULL,
    confidence double precision NOT NULL CHECK (confidence BETWEEN 0 AND 1),
    created_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX memory_kind_recent ON memory_entry (kind, created_at DESC);

CREATE TABLE world_belief (
    id uuid PRIMARY KEY,
    subject text NOT NULL,
    predicate text NOT NULL,
    object_value text NOT NULL,
    provenance text NOT NULL,
    confidence double precision NOT NULL CHECK (confidence BETWEEN 0 AND 1),
    observed_at timestamptz NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX world_evidence ON world_belief (subject, predicate, observed_at DESC);
