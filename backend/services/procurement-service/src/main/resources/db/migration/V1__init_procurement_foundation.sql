-- SVC-03 (db_procurement) Technical Foundation Migration
-- Note: catalog_units is a minimal foundation aggregate; outbox_events and processed_events
-- implement SRS Section 10/11 Distributed Consistency infrastructure.

CREATE TABLE IF NOT EXISTS catalog_units (
    id          UUID         PRIMARY KEY,
    tenant_id   UUID         NOT NULL,
    code        VARCHAR(32)  NOT NULL,
    name        VARCHAR(120) NOT NULL,
    is_active   BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP WITH TIME ZONE  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uq_catalog_units_tenant_code UNIQUE (tenant_id, code),
    CONSTRAINT chk_catalog_units_code_nonempty CHECK (LENGTH(TRIM(code)) > 0)
);

CREATE INDEX IF NOT EXISTS idx_catalog_units_tenant ON catalog_units (tenant_id);

CREATE TABLE IF NOT EXISTS outbox_events (
    event_id       UUID         PRIMARY KEY,
    tenant_id      UUID         NOT NULL,
    aggregate_type VARCHAR(64)  NOT NULL,
    aggregate_id   UUID         NOT NULL,
    event_type     VARCHAR(100) NOT NULL,
    broker_target  VARCHAR(16)  NOT NULL,
    destination    VARCHAR(128) NOT NULL,
    payload_json   TEXT         NOT NULL,
    correlation_id VARCHAR(64),
    status         VARCHAR(24)  NOT NULL DEFAULT 'PENDING',
    retry_count    INT          NOT NULL DEFAULT 0,
    created_at     TIMESTAMP WITH TIME ZONE  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    published_at   TIMESTAMP WITH TIME ZONE,
    CONSTRAINT chk_outbox_broker_target CHECK (broker_target IN ('KAFKA', 'RABBITMQ')),
    CONSTRAINT chk_outbox_status CHECK (status IN ('PENDING', 'PUBLISHED', 'FAILED'))
);

CREATE INDEX IF NOT EXISTS idx_outbox_pending ON outbox_events (status, created_at);

CREATE TABLE IF NOT EXISTS processed_events (
    event_id       UUID         NOT NULL,
    consumer_group VARCHAR(100) NOT NULL,
    processed_at   TIMESTAMP WITH TIME ZONE  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (event_id, consumer_group)
);
