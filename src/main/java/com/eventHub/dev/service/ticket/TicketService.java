package com.eventHub.dev.service.ticket;

import java.util.List;

import com.eventHub.dev.DTO.TicketRequest;
import com.eventHub.dev.model.Ticket;

public interface TicketService {
    public Ticket buyTicket(TicketRequest ticketRequest);

    public void cancelTicket(long id);

    public Ticket getTicket(long id);

    public List<Ticket> getTicketsByUserId(long userId);
}
