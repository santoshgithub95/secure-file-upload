package com.example.securefileupload.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncFileProcessingService {

    private final MalwareScanService malwareScanService;

    public AsyncFileProcessingService(MalwareScanService malwareScanService) {
        this.malwareScanService = malwareScanService;
    }

    @Async
    public void processFileAsync(String fileId) {

        System.out.println("Async processing started for file: " + fileId);

        malwareScanService.scanFile(fileId);

        System.out.println("Async processing completed for file: " + fileId);
    }
}