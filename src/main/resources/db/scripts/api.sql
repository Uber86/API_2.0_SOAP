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

--changeset oss:3
CREATE TABLE request_results(
    id BIGSERIAL PRIMARY KEY,
    request_id_portal VARCHAR(255),
    request_id_epgu VARCHAR(255),
    request_version INTEGER,
    status VARCHAR(20),
    message VARCHAR(255),
    is_sent BOOLEAN,
    xml_file_id BIGINT REFERENCES xml_files(id)
);

--changeset oss:4
CREATE TABLE get_request_results(
    id BIGSERIAL PRIMARY KEY,
    message VARCHAR(255),
    processing_date VARCHAR(255),
    processing_status VARCHAR(50),
    request_id_portal VARCHAR(255),
    request_id_epgU VARCHAR(255),
    request_result_id BIGINT REFERENCES request_results(id)
);

