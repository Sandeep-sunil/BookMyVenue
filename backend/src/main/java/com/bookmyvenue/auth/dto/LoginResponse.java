package com.bookmyvenue.auth.dto;

import java.time.Instant;
import com.bookmyvenue.auth.Role;

public class LoginResponse {

    private Long id;
    private String name;
    private String email;
    private Role role;
    private Instant createdAt;
    private String accessToken;
    private String tokenType;

    public LoginResponse(
            Long id,
            String name,
            String email,
            Role role,
            Instant createdAt,
            String accessToken) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.createdAt = createdAt;
        this.accessToken = accessToken;
        this.tokenType = "Bearer";
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Role getRole() { return role; }
    public Instant getCreatedAt() { return createdAt; }
    public String getAccessToken() { return accessToken; }
    public String getTokenType() { return tokenType; }
}