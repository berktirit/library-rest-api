CREATE TABLE author (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        birth_date DATE,
                        country VARCHAR(255)
);

CREATE TABLE publisher (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(255) NOT NULL,
                           establishment_year INT,
                           address VARCHAR(255)
);

CREATE TABLE category (
                          id BIGSERIAL PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          description VARCHAR(255)
);

CREATE TABLE book (
                      id BIGSERIAL PRIMARY KEY,
                      name VARCHAR(255) NOT NULL,
                      publication_year INT,
                      stock INT DEFAULT 0,
                      author_id BIGINT NOT NULL REFERENCES author(id),
                      publisher_id BIGINT NOT NULL REFERENCES publisher(id)
);

CREATE TABLE book_category (
                               book_id BIGINT NOT NULL REFERENCES book(id),
                               category_id BIGINT NOT NULL REFERENCES category(id),
                               PRIMARY KEY (book_id, category_id)
);

CREATE TABLE book_borrowing (
                                id BIGSERIAL PRIMARY KEY,
                                borrower_name VARCHAR(255) NOT NULL,
                                borrowing_date DATE NOT NULL,
                                return_date DATE,
                                book_id BIGINT NOT NULL REFERENCES book(id)
);

-- seed
INSERT INTO author(id, name, birth_date, country) VALUES
    (1,'George Orwell','1903-06-25','UK');

INSERT INTO publisher(id, name, establishment_year, address) VALUES
    (1,'Secker & Warburg',1935,'London');

INSERT INTO category(id, name, description) VALUES
                                                (1,'Dystopia','Dystopian novels'),
                                                (2,'Classic','Classic literature');

INSERT INTO book(id, name, publication_year, stock, author_id, publisher_id) VALUES
    (1,'1984',1949,3,1,1);

INSERT INTO book_category(book_id, category_id) VALUES (1,1),(1,2);
