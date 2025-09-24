package com.popcornpal.exception;

public class ShowDoesNotExists extends RuntimeException {

    // Default constructor
    public ShowDoesNotExists() {
        super("Show does not exist.");
    }

    // Constructor that accepts a custom message
    public ShowDoesNotExists(String message) {
        super(message);
    }
}