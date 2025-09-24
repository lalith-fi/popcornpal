package com.popcornpal.exception;

public class TicketDoesNotExist extends RuntimeException {

    public TicketDoesNotExist() {
        super("The specified ticket does not exist.");
    }

    public TicketDoesNotExist(String message) {
        super(message);
    }
}
