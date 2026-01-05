package com.example.gestion_ticket.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data

public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true , nullable = false)
    private String reference;
    @Column(nullable = false , length = 100)
    private String titre;
    @Column(nullable = false , length = 1000)
    private String description;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Priorite priorite;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Statut statut;
    @Column(nullable = false)
    private LocalDate createdAt;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Categorie categorie;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @OneToMany(mappedBy = "ticket" , cascade = CascadeType.ALL , orphanRemoval = true)
    private List<Commentaire> commentaireList = new ArrayList<>();
    public void addCommentaire(Commentaire commentaire){
        this.commentaireList.add(commentaire);
        commentaire.setTicket(this);
    }
    @PrePersist
    protected void init(){
        createdAt = LocalDate.now();
        if(statut == null){
            statut = Statut.OUVERT;
        }
    }
}
