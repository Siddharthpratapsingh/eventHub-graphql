package com.eventHub.dev.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.eventHub.dev.DTO.VenueRequest;
import com.eventHub.dev.model.Venue;
import com.eventHub.dev.service.venue.VenueService;

@Controller
public class VenueController {

    private final VenueService venueService;

    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }
    
    @MutationMapping
    public Venue createVenue(@Argument("input") VenueRequest venueRequest) {
        return venueService.createVenue(venueRequest);
    }

    @MutationMapping
    public Venue updateVenue(@Argument long id, @Argument("input") VenueRequest venueRequest) {
        return venueService.updateVenue(id, venueRequest);
    }

    @MutationMapping
    public void deleteVenue(@Argument long id) {
        venueService.deleteVenue(id);
    }

    @QueryMapping
    public Optional<Venue> getVenue(@Argument long id) {
        return venueService.getVenue(id);
    }

    @QueryMapping
    public List<Venue> getAllVenues() {
        return venueService.getAllVenues();
    }
    
}
