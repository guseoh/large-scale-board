CREATE TABLE IF NOT EXISTS members
(
    id            BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    email         VARCHAR(254) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    CONSTRAINT uk_members_email UNIQUE (email)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS articles
(
    id        BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    title     VARCHAR(100) NOT NULL,
    content   LONGTEXT     NOT NULL,
    author_id BIGINT       NULL,
    CONSTRAINT fk_articles_author
        FOREIGN KEY (author_id) REFERENCES members (id)
        ON DELETE RESTRICT
) ENGINE = InnoDB;