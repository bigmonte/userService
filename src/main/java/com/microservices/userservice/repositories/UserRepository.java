package com.microservices.userservice.repositories;

import com.microservices.userservice.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository <User, Integer>{
    Optional<User> findByEmail(String email);
}
