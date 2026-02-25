package com.eventHub.dev.controller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.eventHub.dev.DTO.TicketRequest;
import com.eventHub.dev.model.Ticket;
import com.eventHub.dev.service.ticket.TicketService;

@Controller
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }
    
    @MutationMapping
    public Ticket buyTicket(@Argument("input") TicketRequest ticketRequest) {
        return ticketService.buyTicket(ticketRequest);
    }
    
    @MutationMapping
    public void cancelTicket(@Argument long id) {
        ticketService.cancelTicket(id);
    }

    @QueryMapping
    public Ticket getTicket(@Argument long id) {
        return ticketService.getTicket(id);
    }

    @QueryMapping
    public List<Ticket> getTicketsByUserId(@Argument("id") long userId) {
        return ticketService.getTicketsByUserId(userId);
    }
    
}
