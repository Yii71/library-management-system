# Library Management System

A REST API for managing a library's book inventory. Built with Java 17, Spring Boot, MyBatis, and MySQL.

| Method | Endpoint | Action | Success |
| --- | --- | --- | --- |
| GET | `/books` | List all books | 200 OK |
| POST | `/books` | Add a book and return its generated ID with the book details | 201 Created |
| PUT | `/books/{id}/stock?stock=5` | Set the stock count to 5 | 204 No Content |
| DELETE | `/books/{id}` | Delete a book | 204 No Content |

## Run locally

Install JDK 17, MySQL 8.0 (server and command-line client), and curl. The project includes the Maven Wrapper. The commands below use Bash or Zsh.

### 1. Import the database

Start MySQL on `localhost:3306`. From the repository root, run the following commands with a MySQL account that can create databases and tables. Replace `your_mysql_username` with your account name.

```bash
export DB_USERNAME=your_mysql_username
mysql -h localhost -P 3306 -u "$DB_USERNAME" -p < library-api/sql/schema.sql
```

Enter your MySQL password when prompted. The [schema script](library-api/sql/schema.sql) creates `library_db` and seeds the `book`, `user`, and `borrow_record` tables. On a fresh database, the final queries show three books, two users, and three borrowing records.

### 2. Start the API

In the same terminal, enter your MySQL password again for Spring Boot. The input stays hidden.

```bash
printf 'MySQL password: '
read -rs DB_PASSWORD
printf '\n'
export DB_PASSWORD
cd library-api
./mvnw spring-boot:run
```

Leave the server running. The default base URL is `http://localhost:8080`. See [application.properties](library-api/src/main/resources/application.properties) for the database connection settings.

## Try the API

Open a second terminal and run the examples in order.

### List all books

```bash
curl -i http://localhost:8080/books
```

The response body is a JSON array. An empty catalog returns `[]`.

### Add a book

Provide a nonblank title (up to 255 characters), a nonblank author (up to 100 characters), and a nonnegative integer stock count.

```bash
curl -i -X POST http://localhost:8080/books \
  -H 'Content-Type: application/json' \
  -d '{"title":"Thinking in Java","author":"Bruce Eckel","stock":2}'
```

Example response body on a fresh database:

```json
{"id":4,"title":"Thinking in Java","author":"Bruce Eckel","stock":2}
```

### Update stock

Enter the ID returned by the POST request. This sets the total stock to 5. Run the list request again to verify the change.

```bash
printf 'New book ID: '
read -r BOOK_ID
curl -i -X PUT "http://localhost:8080/books/${BOOK_ID}/stock?stock=5"
```

### Delete the new book

Use the same terminal so `BOOK_ID` still refers to the book you added.

```bash
curl -i -X DELETE "http://localhost:8080/books/${BOOK_ID}"
```

Both update and delete return an empty body on success. A missing book returns `404 Not Found`. Deleting a book referenced by a borrowing record returns `409 Conflict`. All three sample books have borrowing records.

## Run tests

From the repository root, run the test suite with the database environment variables set as above.

```bash
cd library-api
./mvnw test
```
