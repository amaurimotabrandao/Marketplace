
--liquibase formatted sql

--changeset marketplace:002

CREATE SCHEMA IF NOT EXISTS marketplace;

-- ==========================================
-- BUSINESS
-- ==========================================

CREATE TABLE marketplace.business (
    id UUID PRIMARY KEY,
    business_id UUID,
    user_id UUID,
    created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated TIMESTAMP,
    nome VARCHAR(255) NOT NULL,
    foto VARCHAR(255),
    cnpj VARCHAR(20),
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

-- ==========================================
-- USER
-- ==========================================

CREATE TABLE marketplace."user" (
    id UUID PRIMARY KEY,
    business_id UUID,
    user_id UUID,
    created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated TIMESTAMP,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

-- ==========================================
-- PRODUCT
-- ==========================================

CREATE TABLE marketplace.product (
    id UUID PRIMARY KEY,
    business_id UUID NOT NULL,
    user_id UUID NOT NULL,
    created TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated TIMESTAMP,
    nome VARCHAR(150) NOT NULL,
    descricao VARCHAR(1000) NOT NULL,
    preco NUMERIC(12,2) NOT NULL,
    quantidade_estoque INTEGER NOT NULL DEFAULT 0,
    sku VARCHAR(11) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

-- ==========================================
-- INITIAL BUSINESS
-- ==========================================

INSERT INTO marketplace.business (
    id,
    nome,
    cnpj
) VALUES (
    '11111111-1111-1111-1111-111111111111',
    'Marketplace Admin',
    NULL
);

-- ==========================================
-- INITIAL USER
-- ==========================================

INSERT INTO marketplace."user" (
    id,
    nome,
    email,
    password_hash,
    ativo
) VALUES (
    '22222222-2222-2222-2222-222222222222',
    'Administrador',
    'admin@marketplace.local',
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    TRUE
);

-- ==========================================
-- INDEX UNICO SKU
-- ==========================================
CREATE UNIQUE INDEX ux_product_business_sku
    ON marketplace.product (business_id, sku)
    WHERE ativo = TRUE;

-- ==========================================
-- UPDATE RELATIONSHIPS
-- ==========================================

-- Business
UPDATE marketplace.business
SET
    business_id = id,
    user_id = '22222222-2222-2222-2222-222222222222'
WHERE id = '11111111-1111-1111-1111-111111111111';

-- User
UPDATE marketplace."user"
SET
    business_id = '11111111-1111-1111-1111-111111111111',
    user_id = id
WHERE id = '22222222-2222-2222-2222-222222222222';

-- ==========================================
-- NOT NULL CONSTRAINTS
-- ==========================================

ALTER TABLE marketplace.business
    ALTER COLUMN business_id SET NOT NULL,
    ALTER COLUMN user_id SET NOT NULL;

ALTER TABLE marketplace."user"
    ALTER COLUMN business_id SET NOT NULL,
    ALTER COLUMN user_id SET NOT NULL;

-- ==========================================
-- FOREIGN KEYS
-- ==========================================

ALTER TABLE marketplace.business
    ADD CONSTRAINT fk_business_business
    FOREIGN KEY (business_id)
    REFERENCES marketplace.business(id);

ALTER TABLE marketplace.business
    ADD CONSTRAINT fk_business_user
    FOREIGN KEY (user_id)
    REFERENCES marketplace."user"(id);

ALTER TABLE marketplace."user"
    ADD CONSTRAINT fk_user_business
    FOREIGN KEY (business_id)
    REFERENCES marketplace.business(id);

ALTER TABLE marketplace."user"
    ADD CONSTRAINT fk_user_user
    FOREIGN KEY (user_id)
    REFERENCES marketplace."user"(id);

ALTER TABLE marketplace.product
    ADD CONSTRAINT fk_product_business
    FOREIGN KEY (business_id)
    REFERENCES marketplace.business(id);

ALTER TABLE marketplace.product
    ADD CONSTRAINT fk_product_user
    FOREIGN KEY (user_id)
    REFERENCES marketplace."user"(id);

--rollback ALTER TABLE marketplace.product DROP CONSTRAINT fk_product_user;
--rollback ALTER TABLE marketplace.product DROP CONSTRAINT fk_product_business;
--rollback DROP TABLE marketplace.product;
--rollback ALTER TABLE marketplace."user" DROP CONSTRAINT fk_user_user;
--rollback ALTER TABLE marketplace."user" DROP CONSTRAINT fk_user_business;
--rollback ALTER TABLE marketplace.business DROP CONSTRAINT fk_business_user;
--rollback ALTER TABLE marketplace.business DROP CONSTRAINT fk_business_business;
--rollback DROP TABLE marketplace."user";
--rollback DROP TABLE marketplace.business;
