package com.example.gestion_ticket.model.dto;

import jakarta.validation.constraints.NotNull;

public record CommentaireUpdate(
        @NotNull String contenu
) {
}
