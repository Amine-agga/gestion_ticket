package com.example.gestion_ticket.repository;

import com.example.gestion_ticket.model.Commentaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CommentaireRepository extends JpaRepository<Commentaire,Long> {
    Optional<Commentaire> findByReference(String reference);
    List<Commentaire> findByTicketId(Long id);
}
