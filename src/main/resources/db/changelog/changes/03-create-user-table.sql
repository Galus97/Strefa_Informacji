-- liquibase formatted sql

-- changeset michal:create-user-table
CREATE TABLE users (
                       user_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                       first_name VARCHAR(255),
                       last_name VARCHAR(255),
                       email VARCHAR(255) UNIQUE,
                       password VARCHAR(255),
                       is_subscriber BOOLEAN NOT NULL DEFAULT FALSE,
                       is_deleted BOOLEAN NOT NULL DEFAULT FALSE
);

-- changeset michal:insert-sample-users
INSERT INTO users (user_id, first_name, last_name, email, password, is_subscriber, is_deleted)
VALUES
    (1, 'Michal', 'Galus', 'michal@strefainformacji.pl', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5Vz8s3k8V5x7Q6x9m2L4N8p0R2s6K', TRUE, FALSE),
    (2, 'Anna', 'Nowak', 'anna.nowak@strefainformacji.pl', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5Vz8s3k8V5x7Q6x9m2L4N8p0R2s6K', TRUE, FALSE),
    (3, 'Piotr', 'Kowalski', 'piotr.kowalski@strefainformacji.pl', '$2a$10$7EqJtq98hPqEX7fNZaFWoOhi5Vz8s3k8V5x7Q6x9m2L4N8p0R2s6K', FALSE, FALSE);