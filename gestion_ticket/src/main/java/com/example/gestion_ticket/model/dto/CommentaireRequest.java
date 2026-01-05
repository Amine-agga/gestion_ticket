package com.example.gestion_ticket.model.dto;

import jakarta.validation.constraints.NotNull;

public record CommentaireRequest(
        @NotNull String email,
        @NotNull String reference,
        @NotNull String contenu
) {
}
