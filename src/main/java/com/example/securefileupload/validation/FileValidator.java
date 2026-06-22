package com.example.securefileupload.validation;

import com.example.securefileupload.repository.FileMetadataRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
public class FileValidator {

    private final FileMetadataRepository repository;

    private final List<String> allowedTypes = List.of(
            "application/pdf",
            "image/png",
            "image/jpeg"
    );

    private final List<String> allowedExtensions = List.of(
            ".pdf",
            ".png",
            ".jpg",
            ".jpeg"
    );

    public FileValidator(FileMetadataRepository repository) {
        this.repository = repository;
    }

    public void validate(MultipartFile file) {

        if (file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }

        if (file.getSize() > 10 * 1024 * 1024) {
            throw new RuntimeException("File size must be less than 10 MB");
        }

        String originalFileName = file.getOriginalFilename();

        if (originalFileName == null || originalFileName.isBlank()) {
            throw new RuntimeException("Invalid file name");
        }

        String lowerFileName = originalFileName.toLowerCase();

        boolean validExtension = allowedExtensions.stream()
                .anyMatch(lowerFileName::endsWith);

        if (!validExtension) {
            throw new RuntimeException("Only PDF, PNG, JPG and JPEG files are allowed");
        }

        if (!allowedTypes.contains(file.getContentType())) {
            throw new RuntimeException("Invalid MIME type");
        }

        if (repository.existsByOriginalFileNameAndFileSize(originalFileName, file.getSize())) {
            throw new RuntimeException("Duplicate file upload not allowed");
        }
    }
}