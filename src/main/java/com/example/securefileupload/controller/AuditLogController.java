package com.example.securefileupload.controller;

import com.example.securefileupload.entity.AuditLog;
import com.example.securefileupload.repository.AuditLogRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit-logs")
public class AuditLogController {

    private final AuditLogRepository repository;

    public AuditLogController(AuditLogRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<AuditLog> getAllAuditLogs() {
        return repository.findAll();
    }
}