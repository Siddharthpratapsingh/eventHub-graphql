package com.eventHub.dev.service.user;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.eventHub.dev.DTO.UserRequest;
import com.eventHub.dev.DTO.UserResponse;
import com.eventHub.dev.model.User;
import com.eventHub.dev.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        User user = User.builder().name(userRequest.getName()).email(userRequest.getEmail())
                .password(userRequest.getPassword()).phoneNumber(userRequest.getPhoneNumber()).build();
        userRepository.save(user);
        return UserResponse.builder().name(user.getName()).email(user.getEmail()).phoneNumber(String.valueOf(user.getPhoneNumber()))
                .build();
    }

    @Override
    public UserResponse updateUser(long id, UserRequest userRequest) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent() == false) {
            throw new RuntimeException("User not found");
        }

        user.get().setName(userRequest.getName());
        user.get().setEmail(userRequest.getEmail());
        user.get().setPassword(userRequest.getPassword());
        user.get().setPhoneNumber(userRequest.getPhoneNumber());

        userRepository.save(user.get());

        return UserResponse.builder().name(user.get().getName()).email(user.get().getEmail())
                .phoneNumber(String.valueOf(user.get().getPhoneNumber())).build();
    }

    @Override
    public void deleteUser(long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent() == false) {
            throw new RuntimeException("User not found");
        }

        userRepository.delete(user.get());
    }

    @Override
    public UserResponse getUser(long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent() == false)
            throw new RuntimeException("User not found");
        return UserResponse.builder().name(user.get().getName()).email(user.get().getEmail())
                .phoneNumber(String.valueOf(user.get().getPhoneNumber())).build();
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<User> user = userRepository.findAll();

        List<UserResponse> users = user.stream().map(u -> UserResponse.builder().name(u.getName()).email(u.getEmail())
                .phoneNumber(String.valueOf(u.getPhoneNumber())).build()).collect(Collectors.toList());
        return users;
    }

}
