package com.microservices.userservice.controllers;

import com.microservices.userservice.dto.UserRegistrationDTO;
import com.microservices.userservice.dto.UserResponseDTO;
import com.microservices.userservice.entities.User;
import com.microservices.userservice.services.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponseDTO createUser(@Valid @RequestBody UserRegistrationDTO dto) {
        User saved = userService.createUser(dto);
        return new UserResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getSurname(),
                saved.getEmail(),
                saved.getRole()
        );
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Integer id) {
        return userService.getUserById(id);
    }

    @GetMapping("/verifyEmail")
    public boolean verifyEmailUser(@RequestParam String emailCheck) {
        return userService.verifyEmailUser(emailCheck);
    }

    @DeleteMapping("{id}")
    public void deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id); 
    }
}
