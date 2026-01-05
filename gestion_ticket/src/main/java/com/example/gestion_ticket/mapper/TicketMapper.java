package com.example.gestion_ticket.mapper;

import com.example.gestion_ticket.model.Ticket;
import com.example.gestion_ticket.model.dto.TicketResponse;
import org.springframework.stereotype.Component;

@Component
public class TicketMapper {
    public TicketResponse ticketResponse(Ticket ticket){
        return new TicketResponse(
                ticket.getReference(),
                ticket.getTitre(),
                ticket.getDescription(),
                ticket.getPriorite(),
                ticket.getStatut(),
                ticket.getCategorie(),
                ticket.getCreatedAt(),
                ticket.getUser().getEmail(),
                ticket.getCommentaireList().size()
        );
    }
}
