package com.eventHub.dev.service.event;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.eventHub.dev.DTO.EventRequest;
import com.eventHub.dev.enums.EventType;
import com.eventHub.dev.model.Event;
import com.eventHub.dev.model.Ticket;
import com.eventHub.dev.model.Venue;
import com.eventHub.dev.repository.EventRepository;
import com.eventHub.dev.repository.TicketRepository;
import com.eventHub.dev.repository.VenueRepository;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;
    private final TicketRepository ticketRepository;

    public EventServiceImpl(EventRepository eventRepository, VenueRepository venueRepository, TicketRepository ticketRepository) {
        this.eventRepository = eventRepository;
        this.venueRepository = venueRepository;
        this.ticketRepository = ticketRepository;
    }

    @Override
    public Event createEvent(EventRequest eventRequest) {
        Venue venue = venueRepository.findById(eventRequest.getVenueId()).get();
        Event event = Event.builder().name(eventRequest.getName()).description(eventRequest.getDescription())
                .eventStartDate(parseDateTime(eventRequest.getEventStartDate()))
                .eventEndDate(parseDateTime(eventRequest.getEventEndDate()))
                .eventType(EventType.valueOf(eventRequest.getEventType())).venue(venue).build();
        return eventRepository.save(event);
    }

    @Override
    public Event updateEvent(long id, EventRequest eventRequest) {
        Event event = eventRepository.findById(id).get();
        if(event == null) {
            throw new RuntimeException("Event not found");
        }
        Venue venue = venueRepository.findById(eventRequest.getVenueId()).get();
        eventRepository.save(Event.builder().name(eventRequest.getName()).description(eventRequest.getDescription())
                .eventStartDate(parseDateTime(eventRequest.getEventStartDate()))
                .eventEndDate(parseDateTime(eventRequest.getEventEndDate()))
                .eventType(EventType.valueOf(eventRequest.getEventType())).venue(venue).build());
        return event;
    }

    @Override
    public void deleteEvent(long id) {
        eventRepository.delete(eventRepository.findById(id).get());
    }

    @Override
    public Optional<Event> getEvent(long id) {
        return eventRepository.findById(id);
    }

    @Override
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    public List<Event> getEventsByVenueId(long venueId) {
        return eventRepository.findByVenueId(venueId);
    }

    @Override
    public List<Event> getEventsByUserId(long userId) {
        return ticketRepository.findByUserId(userId).stream()
                .map(Ticket::getEvent)
                .distinct()
                .collect(Collectors.toList());
    }

    private LocalDateTime parseDateTime(String dateTimeStr) {
        if (dateTimeStr.contains("T")) {
            return LocalDateTime.parse(dateTimeStr);
        }
        return LocalDate.parse(dateTimeStr).atStartOfDay();
    }
}
