-- liquibase formatted sql

-- changeset michal:create-images-table
CREATE TABLE images (
                        image_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                        src_img VARCHAR(255),
                        alt_img VARCHAR(255),
                        article_id BIGINT NOT NULL,
                        is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
                        CONSTRAINT fk_images_article FOREIGN KEY (article_id) REFERENCES articles (article_id)
);

-- changeset michal:insert-sample-images
INSERT INTO images (image_id, src_img, alt_img, article_id, is_deleted)
VALUES
    (1, '/images/articles/spring-boot-news.jpg', 'Nowosci w Spring Boot - ilustracja', 1, FALSE),
    (2, '/images/articles/jwt-security.jpg', 'Bezpieczenstwo JWT w praktyce - schemat', 2, FALSE),
    (3, '/images/articles/jpa-optimization.jpg', 'Optymalizacja zapytan JPA - wykres', 3, FALSE);