package com.example.securefileupload.controller;

import com.example.securefileupload.entity.Role;
import com.example.securefileupload.repository.RoleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleRepository repository;

    public RoleController(RoleRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Role addRole(@RequestBody Role role) {
        return repository.save(role);
    }

    @GetMapping
    public List<Role> getAllRoles() {
        return repository.findAll();
    }
}