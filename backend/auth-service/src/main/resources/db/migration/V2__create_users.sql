-- V2__add_full_name_to_users.sql
ALTER TABLE users ADD COLUMN full_name VARCHAR(255) NOT NULL;