-- liquibase formatted sql

-- changeset michal:create-articles-tables
CREATE TABLE articles (
                          article_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                          title VARCHAR(255),
                          short_description VARCHAR(255),
                          description TEXT,
                          created_at TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
                          is_deleted BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE article_categories (
                                    article_id BIGINT NOT NULL,
                                    category VARCHAR(255),
                                    CONSTRAINT fk_article_categories_article FOREIGN KEY (article_id) REFERENCES articles (article_id)
);

CREATE TABLE article_tags (
                              article_id BIGINT NOT NULL,
                              tag VARCHAR(255),
                              CONSTRAINT fk_article_tags_article FOREIGN KEY (article_id) REFERENCES articles (article_id)
);

-- changeset michal:insert-sample-articles
INSERT INTO articles (article_id, title, short_description, description, created_at, is_deleted)
VALUES
    (1, 'Nowosci w Spring Boot', 'Krotkie podsumowanie najwazniejszych zmian', 'Szczegolowy opis nowych funkcji, usprawnien wydajnosci oraz zmian w ekosystemie Spring Boot.', CURRENT_TIMESTAMP, FALSE),
    (2, 'Bezpieczenstwo JWT w praktyce', 'Jak poprawnie wdrazac tokeny JWT w API', 'Praktyczny poradnik dotyczacy generowania, podpisywania i weryfikacji tokenow JWT w aplikacjach webowych.', CURRENT_TIMESTAMP, FALSE),
    (3, 'Optymalizacja zapytan JPA', 'Jak uniknac typowych pulapek w Hibernate', 'Omowienie stronicowania, pobierania danych oraz projektowania zapytan w Spring Data JPA z naciskiem na wydajnosc.', CURRENT_TIMESTAMP, FALSE);

INSERT INTO article_categories (article_id, category)
VALUES
    (1, 'TECHNOLOGY'),
    (2, 'SECURITY'),
    (3, 'PROGRAMMING');

INSERT INTO article_tags (article_id, tag)
VALUES
    (1, 'SPRING'),
    (2, 'JWT'),
    (3, 'JPA');