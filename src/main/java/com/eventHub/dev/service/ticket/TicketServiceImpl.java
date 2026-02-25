package com.eventHub.dev.service.ticket;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.eventHub.dev.DTO.TicketRequest;
import com.eventHub.dev.enums.TicketType;
import com.eventHub.dev.model.Event;
import com.eventHub.dev.model.Ticket;
import com.eventHub.dev.model.User;
import com.eventHub.dev.repository.EventRepository;
import com.eventHub.dev.repository.TicketRepository;
import com.eventHub.dev.repository.UserRepository;

@Service
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    public TicketServiceImpl(TicketRepository ticketRepository, UserRepository userRepository,
            EventRepository eventRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
        this.eventRepository = eventRepository;
    }

    @Override
    public Ticket buyTicket(TicketRequest ticketRequest) {
        User user = userRepository.findById(ticketRequest.getUserId()).get();
        if (user == null)
            throw new RuntimeException("User not found");
        Event event = eventRepository.findById(ticketRequest.getEventId()).get();
        if (event == null)
            throw new RuntimeException("Event not found");

        if (event.getVenue().getTotalSeatingCapacity() < ticketRequest.getQuantity())
            throw new RuntimeException("All seats are booked");

        int price = ticketRequest.getQuantity() * TicketType.valueOf(ticketRequest.getTicketType()).getPrice();

        Ticket ticket = Ticket.builder().ticketType(TicketType.valueOf(ticketRequest.getTicketType()))
                .price(price)
                .quantity(ticketRequest.getQuantity()).event(event).user(user).build();
                
        return ticketRepository.save(ticket);
    }

    @Override
    public void cancelTicket(long id) {
        Ticket ticket = ticketRepository.findById(id).get();
        if (ticket == null)
            throw new RuntimeException("Ticket not found");
        if (ticket.getEvent().getEventEndDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Event is already over");
        }
        ticketRepository.delete(ticket);
    }

    @Override
    public Ticket getTicket(long id) {
        if (ticketRepository.findById(id).get() == null)
            throw new RuntimeException("Ticket not found");
        return ticketRepository.findById(id).get();
    }

    @Override
    public List<Ticket> getTicketsByUserId(long userId) {
        List<Ticket> ticket = ticketRepository.findByUserId(userId);
        if (ticket == null)
            throw new RuntimeException("Tickets not found");
        return ticketRepository.findByUserId(userId);
    }

}
