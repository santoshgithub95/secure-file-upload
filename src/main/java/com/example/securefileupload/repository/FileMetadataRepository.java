package com.example.securefileupload.repository;

import com.example.securefileupload.entity.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FileMetadataRepository extends JpaRepository<FileMetadata, Long> {

    Optional<FileMetadata> findByFileId(String fileId);

    boolean existsByOriginalFileNameAndFileSize(String originalFileName, Long fileSize);
}