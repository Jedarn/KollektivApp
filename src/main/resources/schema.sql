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
        FOREIGN KEY (stop_id) REFERENCES stops(id)
);

