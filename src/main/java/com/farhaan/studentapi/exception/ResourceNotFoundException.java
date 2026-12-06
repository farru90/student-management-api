package com.farhaan.studentapi.exception;

/**
 * Thrown when a requested entity ID does not exist in persistence.
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
