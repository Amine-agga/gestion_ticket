package com.example.gestion_ticket.service;

import com.example.gestion_ticket.exception.commentaireexception.CannotUpdateCommentaireException;
import com.example.gestion_ticket.exception.commentaireexception.CommentaireNotFoundException;
import com.example.gestion_ticket.exception.ticketexception.TicketNotFoundException;
import com.example.gestion_ticket.exception.userexception.UserNotFoundException;
import com.example.gestion_ticket.mapper.CommentaireMapper;
import com.example.gestion_ticket.model.Commentaire;
import com.example.gestion_ticket.model.Statut;
import com.example.gestion_ticket.model.Ticket;
import com.example.gestion_ticket.model.User;
import com.example.gestion_ticket.model.dto.CommentaireRequest;
import com.example.gestion_ticket.model.dto.CommentaireResponse;
import com.example.gestion_ticket.model.dto.CommentaireUpdate;
import com.example.gestion_ticket.repository.CommentaireRepository;
import com.example.gestion_ticket.repository.TicketRepository;
import com.example.gestion_ticket.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class CommentaireService {
    private final CommentaireRepository commentaireRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final CommentaireMapper mapper;
    public CommentaireService(CommentaireRepository commentaireRepository , TicketRepository ticketRepository , UserRepository userRepository , CommentaireMapper commentaireMapper){
        this.commentaireRepository = commentaireRepository;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.mapper = commentaireMapper;
    }
    @Transactional
    public CommentaireResponse createCommantaire(CommentaireRequest request){
        Ticket ticket = ticketRepository.findByReference(request.reference()).orElseThrow(()-> new TicketNotFoundException("Ticket with this reference "+request.reference()+" not found."));
        User user = userRepository.findByEmail(request.email()).orElseThrow(()-> new UserNotFoundException("User with this email "+request.email()+" not found."));
        Commentaire commentaire = Commentaire.builder()
                .reference(generateReference())
                .contenu(request.contenu())
                .user(user)
                .ticket(ticket)
                .build();
        ticket.addCommentaire(commentaire);
        return mapper.commentaireResponse(commentaire);
    }
    public CommentaireResponse getCommentaireByReference(String reference){
        return commentaireRepository.findByReference(reference).map(mapper::commentaireResponse).orElseThrow(()-> new CommentaireNotFoundException("Comment with this reference "+reference+" not found."));
    }
    public List<CommentaireResponse> getTicketCommentaire(String reference){
        Ticket ticket = ticketRepository.findByReference(reference).orElseThrow(()-> new TicketNotFoundException("Ticket with this reference "+reference+" not found."));
        return commentaireRepository.findByTicketId(ticket.getId()).stream().map(mapper::commentaireResponse).toList();
    }
    @Transactional
    public CommentaireResponse updateCommentaire(String reference , CommentaireUpdate commentaireUpdate){
        Commentaire commentaire = commentaireRepository.findByReference(reference).orElseThrow(()-> new CommentaireNotFoundException("Comment with this reference "+reference+" not found"));
        commentaire.setContenu(commentaireUpdate.contenu());
        return mapper.commentaireResponse(commentaire);
    }
    public String generateReference(){
        int year = LocalDate.now().getYear();
        return "CMT-"+year+"-"+ UUID.randomUUID().toString().substring(0,8).toUpperCase();
    }
}
