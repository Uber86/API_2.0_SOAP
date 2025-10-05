-- liquibase formatted sql

-- changeset oss:1
CREATE TABLE users(
    id BIGSERIAL PRIMARY KEY,
    client_surname VARCHAR(50) ,
    client_name VARCHAR(50) ,
    client_second_name VARCHAR(50) ,
    username VARCHAR(50),
    email VARCHAR(50),
    phone VARCHAR(50),
    password VARCHAR(50),
    role VARCHAR(32)
);

--changeset oss:2
CREATE TABLE xml_files(
    id BIGSERIAL PRIMARY KEY,
    document XML,
    user_id BIGINT REFERENCES users(id)
);
