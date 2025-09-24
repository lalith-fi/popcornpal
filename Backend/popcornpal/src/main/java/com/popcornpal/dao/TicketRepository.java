package com.popcornpal.dao;


import com.popcornpal.entity.Ticket;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TicketRepository {

    @PersistenceContext
    private EntityManager entityManager;

    // Save or update ticket
    @Transactional
    public Ticket save(Ticket ticket) {
        if (ticket.getTicketId() == null) {
            // Creating a new ticket
            entityManager.persist(ticket);
            return ticket;
        } else {
            // Updating an existing ticket
            return entityManager.merge(ticket);
        }
    }

    // Find ticket by ID
    public Ticket findById(Long ticketId) {
        return entityManager.find(Ticket.class, ticketId);
    }

    // Get all tickets
    public List<Ticket> findAll() {
        return entityManager.createQuery("FROM Ticket", Ticket.class).getResultList();
    }

    // Delete ticket by ID
    @Transactional
    public void deleteById(Long ticketId) {
        Ticket ticket = findById(ticketId);
        if (ticket != null) {
            entityManager.remove(ticket);
        }
    }

   
    public List<Ticket> findTicketsByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }

        try {
            return entityManager.createNativeQuery(
                    "SELECT * FROM tickets WHERE user_id = :userId", Ticket.class)
                    .setParameter("userId", userId)
                    .getResultList();
        } catch (Exception e) {
            throw new RuntimeException("Error while fetching tickets for user ID: " + userId, e);
        }
    }

    // Custom query to find tickets by show ID
    public List<Ticket> findByShowId(Long showId) {
        return entityManager.createQuery("FROM Ticket t WHERE t.show.showId = :showId", Ticket.class)
                .setParameter("showId", showId)
                .getResultList();
    }
}
