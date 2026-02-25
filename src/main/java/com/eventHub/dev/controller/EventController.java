package com.eventHub.dev.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.eventHub.dev.DTO.EventRequest;
import com.eventHub.dev.model.Event;
import com.eventHub.dev.service.event.EventService;

@Controller
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @MutationMapping
    public Event createEvent(@Argument("input") EventRequest eventRequest) {
        return eventService.createEvent(eventRequest);
    }

    @MutationMapping
    public Event updateEvent(@Argument long id, @Argument("input") EventRequest eventRequest) {
        return eventService.updateEvent(id, eventRequest);
    }
    
    @MutationMapping
    public void deleteEvent(@Argument long id) {
        eventService.deleteEvent(id);
    }

    @QueryMapping
    public Optional<Event> getEvent(@Argument long id) {
        return eventService.getEvent(id);
    }

    @QueryMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @QueryMapping
    public List<Event> getEventByVenueId(@Argument long venueId) {
        return eventService.getEventsByVenueId(venueId);
    }

    @QueryMapping
    public List<Event> getEventsByUserId(@Argument long userId) {
        return eventService.getEventsByUserId(userId);
    }

}
