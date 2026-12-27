CREATE DATABASE IF NOT EXISTS library_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;
USE library_db;

CREATE TABLE IF NOT EXISTS book (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      title VARCHAR(255) NOT NULL,
                      author VARCHAR(100) NOT NULL,
                      stock INT NOT NULL DEFAULT 1,
                      CONSTRAINT chk_book_stock_nonnegative CHECK (stock >= 0)
);
CREATE TABLE IF NOT EXISTS `user` (
                      id INT PRIMARY KEY AUTO_INCREMENT,
                      name VARCHAR(100) NOT NULL,
                      email VARCHAR(100) UNIQUE NOT NULL
);
CREATE TABLE IF NOT EXISTS borrow_record (
                               id INT PRIMARY KEY AUTO_INCREMENT,
                               user_id INT NOT NULL,
                               book_id INT NOT NULL,
                               borrow_date DATE NOT NULL,
                               return_date DATE,
                               FOREIGN KEY (user_id) REFERENCES `user`(id),
                               FOREIGN KEY (book_id) REFERENCES book(id)
);
INSERT IGNORE INTO library_db.book (id, title, author, stock) VALUES (1, 'Spring Boot in Action', 'Craig Walls', 3);
INSERT IGNORE INTO library_db.book (id, title, author, stock) VALUES (2, 'Effective Java', 'Joshua Bloch', 2);
INSERT IGNORE INTO library_db.book (id, title, author, stock) VALUES (3, 'Clean Code', 'Robert Martin', 1);
INSERT IGNORE INTO library_db.`user` (id, name, email) VALUES (1, '张三', 'zhangsan@mail.com');
INSERT IGNORE INTO library_db.`user` (id, name, email) VALUES (2, '李四', 'lisi@mail.com');
INSERT IGNORE INTO library_db.borrow_record (id, user_id, book_id, borrow_date, return_date) VALUES (1, 1, 1, '2026-07-01', NULL);
INSERT IGNORE INTO library_db.borrow_record (id, user_id, book_id, borrow_date, return_date) VALUES (2, 2, 2, '2026-07-10', '2026-07-20');
INSERT IGNORE INTO library_db.borrow_record (id, user_id, book_id, borrow_date, return_date) VALUES (3, 1, 3, '2026-07-15', NULL);
SELECT * FROM library_db.book;
SELECT * FROM library_db.`user`;
SELECT * FROM library_db.borrow_record;
SELECT u.name AS user_name, b.title AS book_title, r.borrow_date
FROM library_db.borrow_record r
         JOIN library_db.`user` u ON r.user_id = u.id
         JOIN library_db.book b ON r.book_id = b.id
WHERE r.return_date IS NULL;
