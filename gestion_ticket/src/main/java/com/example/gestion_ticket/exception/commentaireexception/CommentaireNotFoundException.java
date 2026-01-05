package com.example.gestion_ticket.exception.commentaireexception;

public class CommentaireNotFoundException extends RuntimeException {
    public CommentaireNotFoundException(String message) {
        super(message);
    }
}
