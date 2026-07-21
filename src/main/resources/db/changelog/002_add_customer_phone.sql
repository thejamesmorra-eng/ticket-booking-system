-- liquibase formatted SQL

-- changeset your_name:002
-- comment: Добавление колонок phone_number в таблицу booking

ALTER TABLE booking
    ADD COLUMN IF NOT EXISTS phone_number VARCHAR(20);

-- rollback ALTER TABLE booking DROP COLUMN IF EXISTS phone_number;