package com.contactapp.exception;

/**
 * Custom exception to indicate invalid contact data.
 */
public class InvalidContactException extends Exception {
    public InvalidContactException(String message) {
        super(message);
    }
}
