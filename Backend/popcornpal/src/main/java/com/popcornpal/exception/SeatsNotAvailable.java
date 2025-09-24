package com.popcornpal.exception;

public class SeatsNotAvailable extends RuntimeException {
    public SeatsNotAvailable() {
        super("The requested seats are not available.");
    }
}