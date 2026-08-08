USE library_db;
CREATE TABLE book (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      title VARCHAR(255) NOT NULL,
                      author VARCHAR(100) NOT NULL,
                      stock INT DEFAULT 1
);
CREATE TABLE user (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      name VARCHAR(100) NOT NULL,
                      email VARCHAR(100) UNIQUE NOT NULL
);
CREATE TABLE borrow_record (
                               id INT PRIMARY KEY AUTO_INCREMENT,
                               user_id INT NOT NULL,
                               book_id INT NOT NULL,
                               borrow_date DATE NOT NULL,
                               return_date DATE,
                               FOREIGN KEY (user_id) REFERENCES user(id),
                               FOREIGN KEY (book_id) REFERENCES book(id)
);
INSERT INTO library_db.book (title, author, stock) VALUES ('Spring Boot in Action', 'Craig Walls', 3);
INSERT INTO library_db.book (title, author, stock) VALUES ('Effective Java', 'Joshua Bloch', 2);
INSERT INTO library_db.book (title, author, stock) VALUES ('Clean Code', 'Robert Martin', 1);
INSERT INTO library_db.user (name, email) VALUES ('张三', 'zhangsan@mail.com');
INSERT INTO library_db.user (name, email) VALUES ('李四', 'lisi@mail.com');
INSERT INTO library_db.borrow_record (user_id, book_id, borrow_date, return_date) VALUES (1, 1, '2026-07-01', NULL);
INSERT INTO library_db.borrow_record (user_id, book_id, borrow_date, return_date) VALUES (2, 2, '2026-07-10', '2026-07-20');
INSERT INTO library_db.borrow_record (user_id, book_id, borrow_date, return_date) VALUES (1, 3, '2026-07-15', NULL);
SELECT * FROM library_db.book;
SELECT * FROM library_db.user;
SELECT * FROM library_db.borrow_record;
SELECT u.name AS user_name, b.title AS book_title, r.borrow_date
FROM library_db.borrow_record r
         JOIN library_db.user u ON r.user_id = u.id
         JOIN library_db.book b ON r.book_id = b.id
WHERE r.return_date IS NULL;