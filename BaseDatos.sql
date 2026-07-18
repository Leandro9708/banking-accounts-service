-- ============================================================
-- Banking Accounts Service - Database Schema
-- PostgreSQL 16
-- ============================================================

-- Client-Person Service Database
-- Run on: banking_client_db
-- ============================================================

CREATE TABLE persons (
    id              BIGSERIAL PRIMARY KEY,
    name            VARCHAR(100) NOT NULL,
    gender          VARCHAR(10) NOT NULL,
    age             INTEGER NOT NULL,
    identification  VARCHAR(20) NOT NULL UNIQUE,
    address         VARCHAR(200),
    phone           VARCHAR(20)
);

CREATE TABLE clients (
    person_id       BIGINT PRIMARY KEY,
    client_id       VARCHAR(20) NOT NULL UNIQUE,
    password        VARCHAR(100) NOT NULL,
    status          BOOLEAN NOT NULL,
    CONSTRAINT fk_clients_person
        FOREIGN KEY (person_id)
        REFERENCES persons (id)
        ON DELETE CASCADE
);

-- Account-Movement Service Database
-- Run on: banking_account_db
-- ============================================================

CREATE TABLE accounts (
    id              BIGSERIAL PRIMARY KEY,
    account_number  VARCHAR(20) NOT NULL UNIQUE,
    account_type    VARCHAR(20) NOT NULL,
    initial_balance NUMERIC(15,2) NOT NULL,
    current_balance NUMERIC(15,2) NOT NULL,
    status          BOOLEAN NOT NULL,
    client_id       VARCHAR(20) NOT NULL
);

CREATE TABLE movements (
    id              BIGSERIAL PRIMARY KEY,
    date            DATE NOT NULL,
    movement_type   VARCHAR(20) NOT NULL,
    value           NUMERIC(15,2) NOT NULL,
    balance         NUMERIC(15,2) NOT NULL,
    account_id      BIGINT NOT NULL,
    CONSTRAINT fk_movements_account
        FOREIGN KEY (account_id)
        REFERENCES accounts (id)
        ON DELETE RESTRICT
);

CREATE INDEX idx_movements_account_date
    ON movements (account_id, date);

CREATE INDEX idx_movements_date
    ON movements (date);

-- ============================================================
-- Seed Data - Test Cases
-- ============================================================

-- Clients
INSERT INTO persons (name, gender, age, identification, address, phone)
VALUES
    ('Jose Lema',         'MALE',   30, '1234567890', 'Otavalo sn y principal',  '098254785'),
    ('Marianela Montalvo', 'FEMALE', 28, '0987654321', 'Amazonas y NNUU',        '097548965'),
    ('Juan Osorio',       'MALE',   35, '1122334455', '13 junio y Equinoccial',  '098874587');

INSERT INTO clients (person_id, client_id, password, status)
VALUES
    (1, 'CLIENT001', '$2a$10$hfb4g6NdPQqq/u1EkmE9ZeJcD4p0KQ/gnGe9yStPwH8tIHuvVdQC6', TRUE),
    (2, 'CLIENT002', '$2a$10$hpS/7wAvBZjj5ASdTBHWJOwmuRT4jlquVo8mho5V.E9PDxGHFtdu2', TRUE),
    (3, 'CLIENT003', '$2a$10$pd9mTsY6rSCW0mW8rXcafO1ERWwM3po/JW.wzjRgdhz4d6QPkZoXi', TRUE);

-- Accounts
INSERT INTO accounts (account_number, account_type, initial_balance, current_balance, status, client_id)
VALUES
    ('478758', 'SAVINGS',  2000.00, 2000.00, TRUE, 'CLIENT001'),
    ('225487', 'CHECKING', 100.00,  100.00,  TRUE, 'CLIENT002'),
    ('495878', 'SAVINGS',  0.00,    0.00,    TRUE, 'CLIENT003'),
    ('496825', 'SAVINGS',  540.00,  540.00,  TRUE, 'CLIENT002');
