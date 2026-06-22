package com.example.securefileupload.repository;

import com.example.securefileupload.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}