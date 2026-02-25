package com.eventHub.dev.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class EventRequest {
    
    private String name;
    private String description;
    private String eventStartDate;
    private String eventEndDate;
    private String eventType;
    private long venueId;
}
