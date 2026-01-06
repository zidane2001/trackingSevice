--liquibase formatted sql

--changeset tracking_service:1
CREATE TABLE tracking_view (
    tracking_id VARCHAR(255) PRIMARY KEY,
    package_id BIGINT NOT NULL,
    description VARCHAR(500),
    current_location VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL CHECK (status IN ('CREATED', 'IN_PROGRESS', 'COMPLETED')),
    start_time TIMESTAMP,
    last_update_time TIMESTAMP,
    completed_at TIMESTAMP,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

--changeset tracking_service:2
CREATE INDEX idx_tracking_view_package_id ON tracking_view(package_id);
CREATE INDEX idx_tracking_view_status ON tracking_view(status);
CREATE INDEX idx_tracking_view_current_location ON tracking_view(current_location);