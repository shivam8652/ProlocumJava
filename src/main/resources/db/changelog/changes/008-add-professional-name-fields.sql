--liquibase formatted sql

--changeset vishal:008-add-professional-name-fields

ALTER TABLE masters.professional_profiles
    ADD COLUMN salutation VARCHAR(10),
    ADD COLUMN first_name VARCHAR(100),
    ADD COLUMN last_name VARCHAR(100);

ALTER TABLE masters.professional_profiles
    ADD CONSTRAINT chk_professional_salutation
    CHECK (salutation IN ('Dr.', 'Ms.', 'Mrs.', 'Mr.', 'M/S'));