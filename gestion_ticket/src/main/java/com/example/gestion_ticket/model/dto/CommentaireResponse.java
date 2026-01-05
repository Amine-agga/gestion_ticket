package com.example.gestion_ticket.model.dto;

import java.time.LocalDate;

public record CommentaireResponse(
        String reference,
        String contenu,
        LocalDate createdAt,
        String userEmail,
        String ticketReference
) {
}
