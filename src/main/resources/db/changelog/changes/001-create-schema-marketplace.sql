--liquibase formatted sql

--changeset marketplace:001
CREATE SCHEMA IF NOT EXISTS marketplace;

--rollback DROP SCHEMA marketplace;