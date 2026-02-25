package com.eventHub.dev.service.venue;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.eventHub.dev.DTO.VenueRequest;
import com.eventHub.dev.enums.VenueType;
import com.eventHub.dev.model.Venue;
import com.eventHub.dev.repository.VenueRepository;

@Service
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    public VenueServiceImpl(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    @Override
    public Venue createVenue(VenueRequest venueRequest) {
        Venue venue = Venue.builder().name(venueRequest.getName()).addressLine1(venueRequest.getAddressLine1())
                .addressLine2(venueRequest.getAddressLine2())
                .city(venueRequest.getCity()).state(venueRequest.getState())
                .zipCode(venueRequest.getZipCode()).country(venueRequest.getCountry())
                .venueType(VenueType.valueOf(venueRequest.getVenueType())).totalSeatingCapacity(venueRequest.getTotalSeatingCapacity())
                .build();
        return venueRepository.save(venue);
    }

    @Override
    public Venue updateVenue(long id, VenueRequest venueRequest) {
        Venue venue = venueRepository.findById(id).get();
        if(venue==null)
            throw new RuntimeException("Venue not found");
        venue = Venue.builder().addressLine1(venueRequest.getAddressLine1()).addressLine2(venueRequest.getAddressLine2())
                .city(venueRequest.getCity()).state(venueRequest.getState()).zipCode(venueRequest.getZipCode())
                .country(venueRequest.getCountry()).venueType(VenueType.valueOf(venueRequest.getVenueType()))
                .totalSeatingCapacity(venueRequest.getTotalSeatingCapacity()).build();
        return venueRepository.save(venue);
    }

    @Override
    public Venue deleteVenue(long id) {
        Venue venue = venueRepository.findById(id).get();
        if(venue==null)
            throw new RuntimeException("Venue not found");
        venueRepository.delete(venue);
        return venue;
    }

    @Override
    public Optional<Venue> getVenue(long id) {
        return venueRepository.findById(id);
    }

    @Override
    public List<Venue> getAllVenues() {
        return venueRepository.findAll();
    }

}
