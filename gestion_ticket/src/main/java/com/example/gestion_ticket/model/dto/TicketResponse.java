package com.example.gestion_ticket.model.dto;

import com.example.gestion_ticket.model.*;

import java.time.LocalDate;

public record TicketResponse(
        String reference,
        String titre,
        String description,
        Priorite priorite,
        Statut statut,
        Categorie categorie,
        LocalDate createdAt,
        String userEmail,
        int nbCommentaires
) {
}
