package com.farhaan.studentapi.exception;

/**
 * Thrown when creating or updating a student with an email already registered.
 */
public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String message) {
        super(message);
    }
}
