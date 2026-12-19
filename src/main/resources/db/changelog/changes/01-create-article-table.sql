-- liquibase formatted sql

-- changeset michal:create-articles-tables
CREATE TABLE articles (
                          article_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                          title VARCHAR(255) NOT NULL,
                          short_description VARCHAR(255),
                          description TEXT,
                          created_at TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
                          is_deleted BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE article_categories (
                                    article_id BIGINT NOT NULL,
                                    category VARCHAR(255) NOT NULL,
                                    CONSTRAINT fk_article_categories_article FOREIGN KEY (article_id) REFERENCES articles (article_id)
);

CREATE TABLE article_tags (
                              article_id BIGINT NOT NULL,
                              tag VARCHAR(255) NOT NULL,
                              CONSTRAINT fk_article_tags_article FOREIGN KEY (article_id) REFERENCES articles (article_id)
);

-- changeset michal:insert-sample-articles
INSERT INTO articles (article_id, title, short_description, description, created_at, is_deleted)
VALUES
    (1, 'Nowe dane o inflacji w Polsce', 'GUS opublikował najnowszy raport dotyczący cen towarów i usług', 'Szczegółowa analiza najnowszych danych makroekonomicznych oraz prognozy ekonomistów na najbliższe kwartały.', CURRENT_TIMESTAMP, FALSE),
    (2, 'Szczyt NATO w sprawie bezpieczeństwa regionu', 'Przywódcy sojuszu omawiają wzmocnienie wschodniej flanki', 'Podsumowanie kluczowych ustaleń ze szczytu, deklaracje wydatków na obronność oraz plany wspólnych ćwiczeń.', CURRENT_TIMESTAMP, FALSE),
    (3, 'Zmiany w przepisach o transformacji energetycznej', 'Sejm pracuje nad nową ustawą wspierającą odnawialne źródła energii', 'Omówienie proponowanych dopłat, nowych regulacji dla prosumentów oraz wpływu zmian na rachunki odbiorców.', CURRENT_TIMESTAMP, FALSE);

INSERT INTO article_categories (article_id, category)
VALUES
    (1, 'GOSPODARKA'),
    (2, 'BEZPIECZENSTWO'),
    (2, 'POLITYKA_ZAGRANICZNA'),
    (3, 'EKOLOGIA'),
    (3, 'POLITYKA_KRAJOWA');

INSERT INTO article_tags (article_id, tag)
VALUES
    (1, 'INFLACJA'),
    (1, 'PODATKI'),
    (2, 'NATO'),
    (2, 'GEOPOLITYKA'),
    (3, 'ENERGETYKA'),
    (3, 'SEJM_SENAT');
