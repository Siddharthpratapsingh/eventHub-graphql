package com.eventHub.dev.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventHub.dev.model.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByUserId(long userId);
    
}
