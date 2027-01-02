--liquibase formatted sql

--changeset vishal:009-support-passwordless-users

ALTER TABLE masters.users
    ALTER COLUMN password DROP NOT NULL;

ALTER TABLE masters.users
    ADD COLUMN auth_method VARCHAR(20)
    NOT NULL DEFAULT 'PASSWORD';

ALTER TABLE masters.users
    ADD CONSTRAINT chk_users_auth_method
    CHECK (
        (auth_method = 'PASSWORD' AND password IS NOT NULL)
        OR
        (auth_method = 'MOBILE_OTP' AND password IS NULL)
    );