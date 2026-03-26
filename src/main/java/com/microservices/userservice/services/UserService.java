package com.microservices.userservice.services;

import com.microservices.userservice.dto.UserRegistrationDTO;
import com.microservices.userservice.dto.UserResponseDTO;
import com.microservices.userservice.entities.User;

import java.util.List;

public interface UserService {
    User createUser(UserRegistrationDTO dto);

    boolean verifyEmailUser(String emailCheck);
    void deleteUser(Integer id);
    boolean isValidMail(String validFormat);
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO getUserById(Integer id);
}

