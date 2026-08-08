package com.library.library_api.controller;

import com.library.library_api.entity.Book;
import com.library.library_api.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    // 1. 查询所有图书（GET）
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // 2. 新增图书（POST）
    @PostMapping
    public Book addBook(@Valid @RequestBody Book book) {
        return bookService.addBook(book);
    }

    // 3. 根据 ID 删除图书（DELETE）
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return "删除成功！";
    }

    // 4. 更新库存（PUT）
    @PutMapping("/{id}/stock")
    public String updateStock(@PathVariable Integer id, @RequestParam Integer stock) {
        bookService.updateStock(id, stock);
        return "库存更新成功！";
    }
}