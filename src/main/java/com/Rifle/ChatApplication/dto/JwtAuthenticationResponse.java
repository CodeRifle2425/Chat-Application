package com.Rifle.ChatApplication.dto;

import com.Rifle.ChatApplication.Domain.Enumerator.Role;

public class JwtAuthenticationResponse {

    private String token;

    private String refreshToken;

    private Role role;

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
