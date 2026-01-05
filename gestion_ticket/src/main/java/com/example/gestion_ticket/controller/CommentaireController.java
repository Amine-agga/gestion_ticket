package com.example.gestion_ticket.controller;

import com.example.gestion_ticket.model.dto.CommentaireRequest;
import com.example.gestion_ticket.model.dto.CommentaireResponse;
import com.example.gestion_ticket.model.dto.CommentaireUpdate;
import com.example.gestion_ticket.service.CommentaireService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commentaires")
public class CommentaireController {
    private final CommentaireService commentaireService;
    public CommentaireController(CommentaireService commentaireService){
        this.commentaireService = commentaireService;
    }
    @GetMapping("/{reference}")
    public ResponseEntity<CommentaireResponse> getCommentaireByReference(@PathVariable String reference){
        return ResponseEntity.ok(commentaireService.getCommentaireByReference(reference));
    }
    @GetMapping("/ticket/{reference}")
    public ResponseEntity<List<CommentaireResponse>> getTicketCommentaire(@PathVariable String reference){
        return ResponseEntity.ok(commentaireService.getTicketCommentaire(ticketReference));
    }
    @PostMapping
    public ResponseEntity<CommentaireResponse> createCommentaire(@Valid @RequestBody CommentaireRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(commentaireService.createCommantaire(request));
    }
    @PutMapping("/{reference}/edit")
    public ResponseEntity<CommentaireResponse> updateCommentaire(@PathVariable String reference , @Valid @RequestBody CommentaireUpdate commentaireUpdate){
        return ResponseEntity.ok(commentaireService.updateCommentaire(reference, commentaireUpdate));
    }

}
