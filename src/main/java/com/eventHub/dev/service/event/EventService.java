package com.eventHub.dev.service.event;

import java.util.List;
import java.util.Optional;

import com.eventHub.dev.DTO.EventRequest;
import com.eventHub.dev.model.Event;

public interface EventService {
    public Event createEvent(EventRequest eventRequest);
    public Event updateEvent(long id, EventRequest eventRequest);
    public void deleteEvent(long id);
    public Optional<Event> getEvent(long id);
    public List<Event> getAllEvents();
    public List<Event> getEventsByVenueId(long venueId);
    public List<Event> getEventsByUserId(long userId);
}
