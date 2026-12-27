package com.library.library_api.service;

import com.library.library_api.entity.Book;
import com.library.library_api.exception.BookDeletionConflictException;
import com.library.library_api.exception.ResourceNotFoundException;
import com.library.library_api.mapper.BookMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    private final BookMapper bookMapper;

    public BookService(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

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
        try {
            if (bookMapper.deleteById(id) == 0) {
                throw new ResourceNotFoundException("图书不存在: " + id);
            }
        } catch (DataIntegrityViolationException ex) {
            throw new BookDeletionConflictException("图书存在借阅记录，不能删除");
        }
    }

    // 更新库存
    public void updateStock(Integer id, Integer stock) {
        if (stock == null || stock < 0) {
            throw new IllegalArgumentException("库存不能为负数或空");
        }
        if (bookMapper.updateStock(id, stock) == 0) {
            throw new ResourceNotFoundException("图书不存在: " + id);
        }
    }
}
