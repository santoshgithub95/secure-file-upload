package com.example.securefileupload.service;

import com.example.securefileupload.audit.AuditService;
import com.example.securefileupload.entity.FileMetadata;
import com.example.securefileupload.repository.FileMetadataRepository;
import com.example.securefileupload.storage.FileStorageService;
import com.example.securefileupload.validation.FileValidator;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class FileService {

    private final FileMetadataRepository repository;
    private final FileValidator fileValidator;
    private final FileStorageService fileStorageService;
    private final AuditService auditService;
    private final AsyncFileProcessingService asyncFileProcessingService;
    private final RateLimitService rateLimitService;

    public FileService(FileMetadataRepository repository,
                       FileValidator fileValidator,
                       FileStorageService fileStorageService,
                       AuditService auditService,
                       AsyncFileProcessingService asyncFileProcessingService,
                       RateLimitService rateLimitService) {

        this.repository = repository;
        this.fileValidator = fileValidator;
        this.fileStorageService = fileStorageService;
        this.auditService = auditService;
        this.asyncFileProcessingService = asyncFileProcessingService;
        this.rateLimitService = rateLimitService;
    }

    public FileMetadata uploadFile(MultipartFile file, String username) throws Exception {

        rateLimitService.checkUploadLimit(username);

        fileValidator.validate(file);

        String originalFileName = file.getOriginalFilename();

        String fileId = UUID.randomUUID().toString();

        String storedFileName = fileId + "_" + originalFileName;

        Path filePath = fileStorageService.saveEncryptedFile(file, storedFileName);

        FileMetadata metadata = new FileMetadata();
        metadata.setFileId(fileId);
        metadata.setOriginalFileName(originalFileName);
        metadata.setStoredFileName(storedFileName);
        metadata.setFileType(file.getContentType());
        metadata.setFileSize(file.getSize());
        metadata.setFilePath(filePath.toString());
        metadata.setUploadedBy(username);
        metadata.setUploadedAt(LocalDateTime.now());

        FileMetadata savedFile = repository.save(metadata);

        auditService.saveLog(savedFile.getFileId(), "UPLOAD", username);

        asyncFileProcessingService.processFileAsync(savedFile.getFileId());

        return savedFile;
    }

    public FileMetadata getFileByFileId(String fileId) {

        return repository.findByFileId(fileId)
                .orElseThrow(() -> new RuntimeException("File not found"));
    }

    public byte[] downloadFile(String fileId, String username) throws Exception {

        FileMetadata metadata = getFileByFileId(fileId);

        byte[] fileData = fileStorageService.readDecryptedFile(metadata.getFilePath());

        auditService.saveLog(fileId, "DOWNLOAD", username);

        return fileData;
    }

    public void deleteFile(String fileId, String username) throws Exception {

        FileMetadata metadata = getFileByFileId(fileId);

        fileStorageService.deleteFile(metadata.getFilePath());

        repository.delete(metadata);

        auditService.saveLog(fileId, "DELETE", username);
    }
}