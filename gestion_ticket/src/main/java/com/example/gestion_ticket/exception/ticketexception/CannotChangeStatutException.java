package com.example.gestion_ticket.exception.ticketexception;

public class CannotChangeStatutException extends RuntimeException {
    public CannotChangeStatutException(String message) {
        super(message);
    }
}
