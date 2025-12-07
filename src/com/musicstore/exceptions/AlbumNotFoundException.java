package com.musicstore.exceptions;

/**
 * Simple checked exception to show exception handling.
 */
public class AlbumNotFoundException extends Exception {
    public AlbumNotFoundException(String message) {
        super(message);
    }
}
