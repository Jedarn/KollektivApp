CREATE TABLE IF NOT EXISTS stops (
    id        VARCHAR(64) PRIMARY KEY,
    name      VARCHAR(255) NOT NULL,
    location  VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS departures (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    stop_id         VARCHAR(64) NOT NULL,
    mode            VARCHAR(32) NOT NULL,
    trip_id         VARCHAR(64) NOT NULL,
    line            VARCHAR(64),
    destination     VARCHAR(255),
    departure_time  TIMESTAMP NOT NULL,
    delay_minutes   INT NOT NULL,
    CONSTRAINT fk_departure_stop
        FOREIGN KEY (stop_id) REFERENCES stops(id),
    CONSTRAINT uq_departure_trip UNIQUE (trip_id)
);

CREATE TABLE IF NOT EXISTS journey_snapshots (
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    from_stop_id   VARCHAR(64) NOT NULL,
    to_stop_id     VARCHAR(64) NOT NULL,
    arrival_time   TIMESTAMP NOT NULL,
    trip_id        VARCHAR(64) NOT NULL,
    journey_json   CLOB NOT NULL,
    seat_json      CLOB,
    fetched_at     TIMESTAMP NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_snapshots_request
    ON journey_snapshots(from_stop_id, to_stop_id, arrival_time);

CREATE UNIQUE INDEX IF NOT EXISTS idx_snapshots_request_trip
    ON journey_snapshots(from_stop_id, to_stop_id, arrival_time, trip_id);
