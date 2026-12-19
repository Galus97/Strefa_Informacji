-- liquibase formatted sql

-- changeset michal:create-images-table
CREATE TABLE images (
                        image_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                        src_img VARCHAR(255) NOT NULL,
                        alt_img VARCHAR(255) NOT NULL,
                        article_id BIGINT NOT NULL,
                        is_deleted BOOLEAN NOT NULL DEFAULT FALSE,
                        CONSTRAINT fk_images_article FOREIGN KEY (article_id) REFERENCES articles (article_id)
);

-- changeset michal:insert-sample-images
INSERT INTO images (image_id, src_img, alt_img, article_id, is_deleted)
VALUES
    (1, '/images/articles/inflacja-polska.jpg', 'Wykres nowych danych o inflacji w Polsce', 1, FALSE),
    (2, '/images/articles/szczyt-nato.jpg', 'Flagi państw członkowskich podczas szczytu NATO', 2, FALSE),
    (3, '/images/articles/transformacja-energetyczna.jpg', 'Turbiny wiatrowe i panele fotowoltaiczne - transformacja energetyczna', 3, FALSE);
