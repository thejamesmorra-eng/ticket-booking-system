-- liquibase formatted sql

-- changeset your_name:001
-- comment: Создание базовых таблиц

CREATE TABLE IF NOT EXISTS events (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    available_tickets INTEGER
);

CREATE TABLE IF NOT EXISTS booking (
    id BIGSERIAL PRIMARY KEY,
    customer_email VARCHAR(255),
    ticket_count INTEGER,
    status VARCHAR(50),
    event_id BIGINT,
    CONSTRAINT fk_booking_event FOREIGN KEY (event_id) REFERENCES events(id)
);

-- rollback DROP TABLE IF EXISTS booking CASCADE;
-- rollback DROP TABLE IF EXISTS events CASCADE;