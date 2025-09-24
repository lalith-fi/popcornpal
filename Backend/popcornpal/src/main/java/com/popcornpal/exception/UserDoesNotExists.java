package com.popcornpal.exception;

public class UserDoesNotExists extends RuntimeException {
    public UserDoesNotExists() {
        super("The user does not exist.");
    }
}