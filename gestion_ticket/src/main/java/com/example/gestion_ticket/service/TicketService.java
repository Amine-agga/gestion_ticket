package com.example.gestion_ticket.service;

import com.example.gestion_ticket.exception.ticketexception.CannotChangeStatutException;
import com.example.gestion_ticket.exception.ticketexception.CannotUpdateTicketException;
import com.example.gestion_ticket.exception.ticketexception.TicketNotFoundException;
import com.example.gestion_ticket.exception.userexception.UserNotFoundException;
import com.example.gestion_ticket.mapper.TicketMapper;
import com.example.gestion_ticket.model.Statut;
import com.example.gestion_ticket.model.Ticket;
import com.example.gestion_ticket.model.User;
import com.example.gestion_ticket.model.dto.TicketRequest;
import com.example.gestion_ticket.model.dto.TicketResponse;
import com.example.gestion_ticket.model.dto.TicketUpdate;
import com.example.gestion_ticket.repository.TicketRepository;
import com.example.gestion_ticket.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class TicketService {
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final TicketMapper mapper;
    public TicketService(TicketRepository ticketRepository , UserRepository userRepository , TicketMapper ticketMapper){
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.mapper = ticketMapper;
    }
    @Transactional
    public TicketResponse createTicket(TicketRequest request){
        User user = userRepository.findByEmail(request.email()).orElseThrow(()-> new UserNotFoundException("User with this email "+request.email()+" not found."));
        Ticket ticket = Ticket.builder()
                .titre(request.titre())
                .description(request.description())
                .categorie(request.categorie())
                .priorite(request.priorite())
                .reference(generateReference())
                .user(user)
                .build();
        Ticket saved = ticketRepository.save(ticket);
        return mapper.ticketResponse(saved);
    }
    public List<TicketResponse> getallTickets(){
        return ticketRepository.findAll()
                .stream()
                .map(mapper::ticketResponse)
                .toList();
    }
    public TicketResponse getTicketByReference(String reference){
        return ticketRepository.findByReference(reference).map(mapper::ticketResponse).orElseThrow(()-> new TicketNotFoundException("Ticket with this reference "+reference+" not found."));
    }
    @Transactional
    public TicketResponse updateTicket(String reference, TicketUpdate ticketUpdate){
        Ticket ticket = ticketRepository.findByReference(reference).orElseThrow(()-> new TicketNotFoundException("Ticket with this reference "+reference+" not found."));
        if(ticket.getStatut() == Statut.FERME || ticket.getStatut() == Statut.RESOLU) throw new CannotUpdateTicketException("Cannot update this ticket Status -> "+ticket.getStatut());
        ticket.setCategorie(ticketUpdate.categorie());
        ticket.setPriorite(ticketUpdate.priorite());
        ticket.setTitre(ticketUpdate.titre());
        ticket.setDescription(ticketUpdate.description());
        return mapper.ticketResponse(ticket);
    }
    @Transactional
    public void markAsEnCours(String reference){
        Ticket ticket = ticketRepository.findByReference(reference).orElseThrow(()-> new TicketNotFoundException("Ticket with this reference "+reference+" not found."));
        if(ticket.getStatut() != Statut.OUVERT) throw new CannotChangeStatutException("Cannot change statut.");
        ticket.setStatut(Statut.EN_COURS);
    }
    @Transactional
    public void markAsFerme(String reference){
        Ticket ticket = ticketRepository.findByReference(reference).orElseThrow(()-> new TicketNotFoundException("Ticket with this reference "+reference+" not found."));
        if(ticket.getStatut() != Statut.RESOLU) throw new CannotChangeStatutException("Cannot change statut.");
        ticket.setStatut(Statut.FERME);
    }
    @Transactional
    public void markAsResolu(String reference){
        Ticket ticket = ticketRepository.findByReference(reference).orElseThrow(()-> new TicketNotFoundException("Ticket with this reference "+reference+" not found."));
        if(ticket.getStatut() != Statut.EN_COURS) throw new CannotChangeStatutException("Cannot change statut.");
        ticket.setStatut(Statut.RESOLU);
    }
    public String generateReference(){
        int year = LocalDate.now().getYear();
        return "TCK-"+year+"-"+ UUID.randomUUID().toString().substring(0,8).toUpperCase();
    }
}
