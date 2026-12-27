package com.library.library_api.exception;

public class BookDeletionConflictException extends RuntimeException {
    public BookDeletionConflictException(String message) {
        super(message);
    }
}
