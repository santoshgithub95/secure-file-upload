package com.example.securefileupload.audit;

import com.example.securefileupload.entity.AuditLog;
import com.example.securefileupload.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    private final AuditLogRepository repository;

    public AuditService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public void saveLog(String fileId, String action, String username) {

        AuditLog log = new AuditLog();
        log.setFileId(fileId);
        log.setAction(action);
        log.setUsername(username);
        log.setActionTime(LocalDateTime.now());

        repository.save(log);
    }
}