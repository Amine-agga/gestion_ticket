package com.example.gestion_ticket.mapper;

import com.example.gestion_ticket.model.Commentaire;
import com.example.gestion_ticket.model.dto.CommentaireResponse;
import org.springframework.stereotype.Component;

@Component
public class CommentaireMapper {
    public CommentaireResponse commentaireResponse(Commentaire commentaire){
        return new CommentaireResponse(
                commentaire.getReference(),
                commentaire.getContenu(),
                commentaire.getCreatedAt(),
                commentaire.getUser().getEmail(),
                commentaire.getTicket().getReference()
        );
    }
}
