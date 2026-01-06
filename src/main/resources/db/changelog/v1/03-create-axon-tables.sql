--liquibase formatted sql

--changeset tracking_service:5
-- Axon Framework tables for Event Sourcing
CREATE TABLE domain_event_entry
(
    global_index BIGSERIAL PRIMARY KEY,
    event_identifier VARCHAR(255) NOT NULL UNIQUE,
    aggregate_identifier VARCHAR(255) NOT NULL,
    sequence_number BIGINT NOT NULL,
    type VARCHAR(255) NOT NULL,
    event_type VARCHAR(255) NOT NULL,
    payload_revision VARCHAR(255),
    payload JSONB NOT NULL,
    meta_data JSONB,
    payload_type VARCHAR(255) NOT NULL,
    time_stamp VARCHAR(255) NOT NULL,
    UNIQUE (aggregate_identifier, sequence_number)
);

--changeset tracking_service:6
CREATE TABLE snapshot_event_entry
(
    aggregate_identifier VARCHAR(255) NOT NULL,
    sequence_number BIGINT NOT NULL,
    type VARCHAR(255) NOT NULL,
    event_identifier VARCHAR(255) NOT NULL UNIQUE,
    meta_data JSONB,
    payload JSONB NOT NULL,
    payload_revision VARCHAR(255),
    payload_type VARCHAR(255) NOT NULL,
    time_stamp VARCHAR(255) NOT NULL,
    PRIMARY KEY (aggregate_identifier, sequence_number)
);

--changeset tracking_service:7
CREATE TABLE association_value_entry
(
    id BIGSERIAL PRIMARY KEY,
    association_key VARCHAR(255) NOT NULL,
    association_value VARCHAR(255),
    saga_id VARCHAR(255) NOT NULL,
    saga_type VARCHAR(255) NOT NULL
);

--changeset tracking_service:8
CREATE TABLE saga_entry
(
    saga_id VARCHAR(255) NOT NULL,
    revision VARCHAR(255),
    saga_type VARCHAR(255),
    serialized_saga JSONB,
    PRIMARY KEY (saga_id)
);

--changeset tracking_service:9
CREATE TABLE token_entry
(
    processor_name VARCHAR(255) NOT NULL,
    segment INTEGER NOT NULL,
    owner VARCHAR(255),
    timestamp VARCHAR(255) NOT NULL,
    token JSONB,
    token_type VARCHAR(255),
    PRIMARY KEY (processor_name, segment)
);

--changeset tracking_service:10
CREATE INDEX idx_domain_event_entry_aggregate_identifier ON domain_event_entry(aggregate_identifier);
CREATE INDEX idx_domain_event_entry_time_stamp ON domain_event_entry(time_stamp);
CREATE INDEX idx_snapshot_event_entry_aggregate_identifier ON snapshot_event_entry(aggregate_identifier);
CREATE INDEX idx_association_value_entry_saga_type ON association_value_entry(saga_type);
CREATE INDEX idx_association_value_entry_saga_id ON association_value_entry(saga_id);
CREATE INDEX idx_token_entry_owner ON token_entry(owner);