package com.example.gestion_ticket.controller;

import com.example.gestion_ticket.model.dto.TicketRequest;
import com.example.gestion_ticket.model.dto.TicketResponse;
import com.example.gestion_ticket.model.dto.TicketUpdate;
import com.example.gestion_ticket.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService ticketService;
    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }
    @GetMapping("/all")
    public ResponseEntity<List<TicketResponse>> getAllTickets(){
        return ResponseEntity.ok(ticketService.getallTickets());
    }
    @GetMapping("/{reference}")
    public ResponseEntity<TicketResponse> getTicketByreference(@PathVariable String reference){
        return ResponseEntity.ok(ticketService.getTicketByReference(reference));
    }
    @PostMapping
    public ResponseEntity<TicketResponse> createTicket(@Valid @RequestBody TicketRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketService.createTicket(request));
    }
    @PutMapping("/{reference}/edit")
    public ResponseEntity<TicketResponse> updateTicket(@PathVariable String reference , @Valid @RequestBody TicketUpdate update){
        return ResponseEntity.ok(ticketService.updateTicket(reference, update));
    }
    @PatchMapping("/{reference}/markAsEnCours")
    public ResponseEntity<Void> markAsEnCours(@PathVariable String reference){
        ticketService.markAsEnCours(reference);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{reference}/markAsFerme")
    public ResponseEntity<Void> markAsFerme(@PathVariable String reference){
        ticketService.markAsFerme(reference);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{reference}/markAsResolu")
    public ResponseEntity<Void> markAsResolu(@PathVariable String reference){
        ticketService.markAsResolu(reference);
        return ResponseEntity.noContent().build();
    }
}
