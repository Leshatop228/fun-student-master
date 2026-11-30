package com.example.student.student.dto;

import java.util.List;

public class AuthResponse {
    private String token;
    private String type;
    private int expiresIn;
    private List<String> roles;

    public AuthResponse() {
    }

    public AuthResponse(String token, String type, int expiresIn, List<String> roles) {
        this.token = token;
        this.type = type;
        this.expiresIn = expiresIn;
        this.roles = roles;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(int expiresIn) {
        this.expiresIn = expiresIn;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
