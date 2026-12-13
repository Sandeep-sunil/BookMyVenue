package com.venuenow.bookmyvenue.auth.dto;

import java.time.Instant;

import com.venuenow.bookmyvenue.auth.Role;

public  class RegisterResponse{
    private Long id;
    private String name;
    private String email;
    private Role role;
    private Instant createdAt;
public RegisterResponse(Long id, String name, String email, Role role, Instant createdAt){
    this.id =id;
    this.name=name;
    this.email=email;
    this.role=role;
    this.createdAt=createdAt;
}

public Long getId(){
    return id;
}
public String getName(){
    return name;
}
public String getEmail(){
    return email;
}
public Role getRole(){
    return role;
}
public Instant getCreatedAt(){
    return createdAt;
}
}