CREATE TABLE IF NOT EXISTS stops (
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    location VARCHAR(160)
);

CREATE TABLE IF NOT EXISTS departures (
    id IDENTITY PRIMARY KEY,
    stop_id VARCHAR(50) NOT NULL,
    mode VARCHAR(20) NOT NULL,
    trip_id VARCHAR(80) NOT NULL,
    line VARCHAR(20),
    destination VARCHAR(160),
    departure_time TIMESTAMP NOT NULL,
    delay_minutes INT NOT NULL,
    CONSTRAINT fk_departures_stop FOREIGN KEY (stop_id) REFERENCES stops(id),
    CONSTRAINT uq_departures_trip UNIQUE (trip_id)
);

CREATE TABLE IF NOT EXISTS journey_snapshots (
    id IDENTITY PRIMARY KEY,
    from_stop_id VARCHAR(50) NOT NULL,
    to_stop_id VARCHAR(50) NOT NULL,
    arrival_time TIMESTAMP NOT NULL,
    trip_id VARCHAR(80) NOT NULL,
    journey_json CLOB NOT NULL,
    seat_json CLOB,
    fetched_at TIMESTAMP NOT NULL
);

CREATE UNIQUE INDEX IF NOT EXISTS idx_snapshots_request_trip
    ON journey_snapshots(from_stop_id, to_stop_id, arrival_time, trip_id);

CREATE INDEX IF NOT EXISTS idx_snapshots_request
    ON journey_snapshots(from_stop_id, to_stop_id, arrival_time);
