package com.example.gestion_ticket.model.dto;

import com.example.gestion_ticket.model.Categorie;
import com.example.gestion_ticket.model.Priorite;
import jakarta.validation.constraints.NotNull;

public record TicketUpdate(
        @NotNull String titre,
        @NotNull String description,
        @NotNull Categorie categorie,
        @NotNull Priorite priorite
        ) {
}
