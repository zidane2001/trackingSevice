--liquibase formatted sql

--changeset tracking_service:3
CREATE TABLE tracking_history (
    history_id BIGSERIAL PRIMARY KEY,
    tracking_id VARCHAR(255) NOT NULL,
    event_type VARCHAR(20) NOT NULL CHECK (event_type IN ('TRACKING_CREATED', 'TRACKING_STARTED', 'LOCATION_UPDATED', 'TRACKING_COMPLETED')),
    location VARCHAR(255),
    event_time TIMESTAMP NOT NULL,
    notes VARCHAR(500),
    recorded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

--changeset tracking_service:4
CREATE INDEX idx_tracking_history_tracking_id ON tracking_history(tracking_id);
CREATE INDEX idx_tracking_history_event_type ON tracking_history(event_type);
CREATE INDEX idx_tracking_history_event_time ON tracking_history(event_time);