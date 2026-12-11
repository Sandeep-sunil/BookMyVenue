package com.venuenow.member1_api.controller;

import com.venuenow.member1_api.model.AppUser;
import com.venuenow.member1_api.repository.AppUserRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/users")
public class AppUserController {

    private final AppUserRepository appUserRepository;

    // Constructor injection
    public AppUserController(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    // POST - Create user
    @PostMapping
    public ResponseEntity<AppUser> createUser(@RequestBody AppUser user) {

        AppUser savedUser = appUserRepository.save(user);

        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    // GET - Retrieve all users
    @GetMapping
    public List<AppUser> getAllUsers() {

        return appUserRepository.findAll();
    }
}