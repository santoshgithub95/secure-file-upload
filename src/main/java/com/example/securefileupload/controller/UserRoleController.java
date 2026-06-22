package com.example.securefileupload.controller;

import com.example.securefileupload.entity.AppUser;
import com.example.securefileupload.entity.Role;
import com.example.securefileupload.entity.UserRole;
import com.example.securefileupload.repository.AppUserRepository;
import com.example.securefileupload.repository.RoleRepository;
import com.example.securefileupload.repository.UserRoleRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-roles")
public class UserRoleController {

    private final UserRoleRepository userRoleRepository;
    private final AppUserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserRoleController(UserRoleRepository userRoleRepository,
                              AppUserRepository userRepository,
                              RoleRepository roleRepository) {
        this.userRoleRepository = userRoleRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @PostMapping("/assign")
    public UserRole assignRole(@RequestParam Long userId, @RequestParam Long roleId) {

        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId());
        userRole.setUsername(user.getUsername());
        userRole.setRoleId(role.getId());
        userRole.setRoleName(role.getRoleName());

        return userRoleRepository.save(userRole);
    }

    @GetMapping
    public List<UserRole> getAllUserRoles() {
        return userRoleRepository.findAll();
    }
}