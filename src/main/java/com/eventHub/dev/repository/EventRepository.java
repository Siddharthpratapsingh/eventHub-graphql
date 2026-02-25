package com.eventHub.dev.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventHub.dev.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByVenueId(Long venueId);
}
