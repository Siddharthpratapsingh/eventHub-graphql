package com.eventHub.dev.controller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.eventHub.dev.DTO.UserRequest;
import com.eventHub.dev.DTO.UserResponse;
import com.eventHub.dev.service.user.UserService;

@Controller
public class UserController {

    private final UserService userService;
    
    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    @MutationMapping
    public UserResponse createUser(@Argument("input") UserRequest userRequest) {
        return userService.createUser(userRequest);
    }

    @QueryMapping
    public UserResponse getUser(@Argument long id) {
        return userService.getUser(id);
    }

    @MutationMapping
    public UserResponse updateUser(@Argument long id, @Argument("input") UserRequest userRequest) {
        return userService.updateUser(id, userRequest);
    }

    @MutationMapping
    public void deleteUser(@Argument long id) {
        userService.deleteUser(id);
    }

    @QueryMapping
    public List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }
}
