package com.microservices.userservice.controllers;

import com.microservices.userservice.dto.LoginRequestDTO;
import com.microservices.userservice.dto.LoginResponseDTO;
import com.microservices.userservice.entities.User;
import com.microservices.userservice.services.JwtService;
import com.microservices.userservice.services.UserServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserServiceImpl userService;
    private final JwtService jwtService;

    public AuthController(UserServiceImpl userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {

        User user = userService.authenticate(request.getEmail(), request.getPassword());

        Map<String, Object> claims = Map.of("role", user.getRole());

        String token = jwtService.generateToken(claims, user.getEmail());

        return new LoginResponseDTO(
                user.getId(),
                user.getName(),   // username
                user.getRole(),   // USER / ADMIN
                token
        );
    }
}
