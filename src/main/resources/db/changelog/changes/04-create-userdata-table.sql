-- liquibase formatted sql

-- changeset michal:create-userdata-table
CREATE TABLE usersData (
                           user_data_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                           city VARCHAR(255),
                           street VARCHAR(255),
                           street_number INT NOT NULL,
                           apartment_number INT NOT NULL,
                           zip_code VARCHAR(255) NOT NULL,
                           phone_number VARCHAR(255) NOT NULL,
                           user_id BIGINT UNIQUE,
                           is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
                           CONSTRAINT fk_usersdata_user FOREIGN KEY (user_id) REFERENCES users (user_id)
);

-- changeset michal:insert-sample-userdata
INSERT INTO usersData (user_data_id, city, street, street_number, apartment_number, zip_code, phone_number, user_id, is_deleted)
VALUES
    (1, 'Lodz', 'Piotrkowska', 100, 12, '90-004', '500111222', 1, FALSE),
    (2, 'Warszawa', 'Marszalkowska', 45, 7, '00-648', '500222333', 2, FALSE),
    (3, 'Krakow', 'Florianska', 18, 3, '31-019', '500333444', 3, FALSE);
