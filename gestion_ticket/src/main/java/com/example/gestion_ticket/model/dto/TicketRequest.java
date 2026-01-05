package com.example.gestion_ticket.model.dto;

import com.example.gestion_ticket.model.Categorie;
import com.example.gestion_ticket.model.Commentaire;
import com.example.gestion_ticket.model.Priorite;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record TicketRequest(
        @NotNull String email,
        @NotNull String titre,
        @NotNull String description,
        @NotNull Priorite priorite,
        @NotNull Categorie categorie
        ) {
}
