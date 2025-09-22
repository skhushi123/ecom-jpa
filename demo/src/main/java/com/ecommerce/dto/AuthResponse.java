package com.ecommerce.dto;

public class AuthResponse {
    private String token;
    private String email;

    // Constructors, Getters, Setters
    public AuthResponse() {}

    public AuthResponse(String token, String email) {
        this.token = token;
        this.email = email;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}