package com.eventHub.dev.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class UserResponse {
    private long id;
    private String name;
    private String email;
    private String phoneNumber;
    
}
