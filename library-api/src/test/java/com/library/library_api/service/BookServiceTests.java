package com.library.library_api.service;

import com.library.library_api.entity.Book;
import com.library.library_api.exception.BookDeletionConflictException;
import com.library.library_api.exception.ResourceNotFoundException;
import com.library.library_api.mapper.BookMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceTests {

    @Mock
    private BookMapper bookMapper;

    @InjectMocks
    private BookService bookService;

    @Test
    void updateStockUpdatesExistingBook() {
        when(bookMapper.updateStock(1, 3)).thenReturn(1);

        bookService.updateStock(1, 3);

        verify(bookMapper).updateStock(1, 3);
    }

    @Test
    void updateStockRejectsNegativeStock() {
        assertThrows(IllegalArgumentException.class, () -> bookService.updateStock(1, -1));
    }

    @Test
    void updateStockThrowsWhenBookDoesNotExist() {
        when(bookMapper.updateStock(99, 3)).thenReturn(0);

        assertThrows(ResourceNotFoundException.class, () -> bookService.updateStock(99, 3));
    }

    @Test
    void deleteThrowsWhenBookDoesNotExist() {
        when(bookMapper.deleteById(99)).thenReturn(0);

        assertThrows(ResourceNotFoundException.class, () -> bookService.deleteBook(99));
    }

    @Test
    void deleteRejectsBookReferencedByBorrowRecord() {
        doThrow(new DataIntegrityViolationException("foreign key"))
                .when(bookMapper).deleteById(1);

        assertThrows(BookDeletionConflictException.class, () -> bookService.deleteBook(1));
    }
}
