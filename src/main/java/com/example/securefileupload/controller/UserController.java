package com.example.securefileupload.controller;

import com.example.securefileupload.entity.AppUser;
import com.example.securefileupload.repository.AppUserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final AppUserRepository repository;

    public UserController(AppUserRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public AppUser addUser(@RequestBody AppUser user) {
        return repository.save(user);
    }

    @GetMapping
    public List<AppUser> getAllUsers() {
        return repository.findAll();
    }
}