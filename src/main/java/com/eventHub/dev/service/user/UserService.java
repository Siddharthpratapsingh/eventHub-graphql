package com.eventHub.dev.service.user;

import java.util.List;

import com.eventHub.dev.DTO.UserRequest;
import com.eventHub.dev.DTO.UserResponse;

public interface UserService {
    public UserResponse createUser(UserRequest userRequest);
    public UserResponse updateUser(long id, UserRequest userRequest);
    public void deleteUser(long id);
    public UserResponse getUser(long id);
    public List<UserResponse> getAllUsers();
}
