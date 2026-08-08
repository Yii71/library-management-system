package com.library.library_api.service;

import com.library.library_api.entity.Book;
import com.library.library_api.mapper.BookMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookMapper bookMapper;

    public List<Book> getAllBooks() {
        return bookMapper.findAll();
    }
    // 新增图书
    public Book addBook(Book book) {
        bookMapper.insert(book);
        return book;  // 返回带 ID 的图书
    }

    // 根据 ID 删除图书
    public void deleteBook(Integer id) {
        bookMapper.deleteById(id);
    }

    // 更新库存
    public void updateStock(Integer id, Integer stock) {
        bookMapper.updateStock(id, stock);
    }
}