package com.microservices.userservice.dto;

public class LoginResponseDTO {
    private Integer userId;
    private String username;
    private String role;
    private String token;

    public LoginResponseDTO(Integer userId, String username, String role, String token) {
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.token = token;
    }

    public String getUsername() { return username; }
    public String getRole() { return role; }
    public String getToken() { return token; }
    public Integer getUserId() {
        return userId;
    }
}
