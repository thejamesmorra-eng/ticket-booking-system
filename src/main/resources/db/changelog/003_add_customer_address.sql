-- liquibase formatted SQL

-- changeset your_name:003
-- comment: Добавление колонок customer_address в таблицу booking

ALTER TABLE booking
    ADD COLUMN IF NOT EXISTS customer_address VARCHAR(50);

-- rollback ALTER TABLE booking DROP COLUMN IF EXISTS customer_address;