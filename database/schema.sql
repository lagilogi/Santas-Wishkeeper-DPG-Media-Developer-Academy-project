CREATE TYPE behavior AS ENUM ('NICE', 'NAUGHTY');

CREATE TABLE persons (
    id SERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    date_of_birth DATE NOT NULL,
    behavior behavior NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    wish_count INT DEFAULT 0
);

CREATE TABLE wishes (
    id SERIAL PRIMARY KEY,
    product_name VARCHAR(255) NOT NULL,
    quantity INTEGER NOT NULL,
    person_id INTEGER REFERENCES persons(id)
);

CREATE TABLE wish_fulfillments (
    id SERIAL PRIMARY KEY,
    wish_id INTEGER NOT NULL UNIQUE REFERENCES wishes(id),
    datetime TIMESTAMP NOT NULL,
    max_hash CHAR(64) NOT NULL,
    nonce BIGINT NOT NULL,
    product_name VARCHAR(255) NOT NULL,
    latitude DOUBLE PRECISION NOT NULL,
    longitude DOUBLE PRECISION NOT NULL,
    santa_hash CHAR(64) NOT NULL
);