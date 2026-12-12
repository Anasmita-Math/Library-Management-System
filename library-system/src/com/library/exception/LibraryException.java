package com.library.exception;

/** Custom checked exception for business-rule violations. */
public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
