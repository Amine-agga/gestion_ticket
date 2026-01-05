package com.example.gestion_ticket.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Commentaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true , nullable = false)
    private String reference;
    @Column(nullable = false , length = 1000)
    private String contenu;
    @Column(nullable = false)
    private LocalDate createdAt;
    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;
    @ManyToOne
    @JoinColumn(name = "ticket_id" , nullable = false)
    @JsonIgnore
    private Ticket ticket;
    @PrePersist
    protected void init(){
        createdAt = LocalDate.now();
    }
}
