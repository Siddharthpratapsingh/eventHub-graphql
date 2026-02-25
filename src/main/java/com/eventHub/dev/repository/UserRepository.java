package com.eventHub.dev.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventHub.dev.model.User;

public interface  UserRepository extends JpaRepository<User, Long> {
    
}
