CREATE TABLE users (
    id             BIGSERIAL       PRIMARY KEY,
    user_id        VARCHAR(14)     NOT NULL UNIQUE,
    first_name     VARCHAR(255)    NOT NULL,
    last_name      VARCHAR(255)    NOT NULL,
    email          VARCHAR(255)    NOT NULL UNIQUE,
    phone          VARCHAR(255),
    age            INTEGER,
    created_at     TIMESTAMP       NOT NULL,
    updated_at     TIMESTAMP
);

-- Indexes for fast lookups
CREATE UNIQUE INDEX IF NOT EXISTS idx_user_id ON users (user_id);
CREATE UNIQUE INDEX IF NOT EXISTS idx_email   ON users (email);
