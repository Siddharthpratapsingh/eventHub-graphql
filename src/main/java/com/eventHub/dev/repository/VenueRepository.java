package com.eventHub.dev.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventHub.dev.model.Venue;

public interface VenueRepository extends JpaRepository<Venue, Long> {
    
}
