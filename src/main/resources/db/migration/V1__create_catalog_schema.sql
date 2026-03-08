CREATE SCHEMA IF NOT EXISTS catalog;

CREATE TABLE catalog.products (
                                  id          BIGSERIAL PRIMARY KEY,
                                  name        VARCHAR(255) NOT NULL,
                                  description TEXT,
                                  price       DOUBLE PRECISION NOT NULL,
                                  stock       INTEGER NOT NULL,
                                  status      VARCHAR(50) NOT NULL
);