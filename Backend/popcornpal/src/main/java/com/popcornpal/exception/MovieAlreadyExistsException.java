package com.popcornpal.exception;

public class MovieAlreadyExistsException extends RuntimeException {

    public MovieAlreadyExistsException() {
        super("Movie already exists.");
    }
}
