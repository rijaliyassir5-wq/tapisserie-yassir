-- =====================================================================
-- Tapisserie App — schéma de base de données (PostgreSQL)
-- NOTE : Hibernate (spring.jpa.hibernate.ddl-auto=update) crée et met à
-- jour ces tables automatiquement au démarrage du backend. Ce fichier
-- documente le modèle et peut servir à initialiser la base manuellement.
-- =====================================================================

CREATE TABLE IF NOT EXISTS users (
    id       BIGSERIAL PRIMARY KEY,
    fullname VARCHAR(255) NOT NULL,
    email    VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,            -- hash BCrypt
    phone    VARCHAR(50),
    address  VARCHAR(255),
    role     VARCHAR(20)  NOT NULL             -- CLIENT | ADMIN
);

CREATE TABLE IF NOT EXISTS requests (
    id         BIGSERIAL PRIMARY KEY,
    user_id    BIGINT NOT NULL REFERENCES users(id),
    room_type  VARCHAR(50) NOT NULL,           -- salon | chambre | cuisine | bureau
    width      DOUBLE PRECISION,
    height     DOUBLE PRECISION,
    length     DOUBLE PRECISION,
    image      VARCHAR(512),                   -- URL publique de la photo
    latitude   DOUBLE PRECISION,
    longitude  DOUBLE PRECISION,
    status     VARCHAR(20) NOT NULL DEFAULT 'PENDING', -- PENDING|VALIDATED|IN_DELIVERY|COMPLETED
    created_at TIMESTAMP   NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS messages (
    id          BIGSERIAL PRIMARY KEY,
    sender_id   BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    content     TEXT,
    image       VARCHAR(512),
    created_at  TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS offers (
    id             BIGSERIAL PRIMARY KEY,
    request_id     BIGINT NOT NULL REFERENCES requests(id),
    price          DOUBLE PRECISION NOT NULL,
    description    TEXT,
    delivery_delay VARCHAR(100),
    status         VARCHAR(20) NOT NULL DEFAULT 'SENT',   -- SENT|ACCEPTED|REJECTED
    created_at     TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX IF NOT EXISTS idx_requests_user      ON requests(user_id);
CREATE INDEX IF NOT EXISTS idx_messages_sender    ON messages(sender_id);
CREATE INDEX IF NOT EXISTS idx_messages_receiver  ON messages(receiver_id);
CREATE INDEX IF NOT EXISTS idx_offers_request     ON offers(request_id);
