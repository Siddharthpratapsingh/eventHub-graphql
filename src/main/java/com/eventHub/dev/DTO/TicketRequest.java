package com.eventHub.dev.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class TicketRequest {

    private String ticketType;
    private int quantity;
    private long eventId;
    private long userId;
    
}
