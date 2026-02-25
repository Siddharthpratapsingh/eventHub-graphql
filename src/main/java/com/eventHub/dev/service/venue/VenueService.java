package com.eventHub.dev.service.venue;

import java.util.List;
import java.util.Optional;

import com.eventHub.dev.DTO.VenueRequest;
import com.eventHub.dev.model.Venue;

public interface VenueService {
    public Venue createVenue(VenueRequest venueRequest);
    public Venue updateVenue(long id, VenueRequest venueRequest);
    public Venue deleteVenue(long id);
    public Optional<Venue> getVenue(long id);
    public List<Venue> getAllVenues();
}
