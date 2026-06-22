package com.example.securefileupload.controller;

import com.example.securefileupload.dto.DownloadUrlResponse;
import com.example.securefileupload.entity.FileMetadata;
import com.example.securefileupload.service.FileService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
public class FileController {

    private final FileService service;

    public FileController(FileService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public ResponseEntity<FileMetadata> uploadFile(@RequestParam("file") MultipartFile file,
                                                   Authentication authentication) throws Exception {

        String username = authentication.getName();

        FileMetadata savedFile = service.uploadFile(file, username);

        return ResponseEntity.ok(savedFile);
    }

    @GetMapping("/{fileId}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileId,
                                                 Authentication authentication) throws Exception {

        String username = authentication.getName();

        FileMetadata metadata = service.getFileByFileId(fileId);

        byte[] decryptedData = service.downloadFile(fileId, username);

        ByteArrayResource resource = new ByteArrayResource(decryptedData);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(metadata.getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + metadata.getOriginalFileName() + "\"")
                .body(resource);
    }

    @GetMapping("/temp-link/{fileId}")
    public ResponseEntity<DownloadUrlResponse> generateTemporaryLink(@PathVariable String fileId) {

        String token = java.util.UUID.randomUUID().toString();

        String url = "http://localhost:8080/api/files/" + fileId + "?tempToken=" + token;

        return ResponseEntity.ok(new DownloadUrlResponse(url));
    }

    @DeleteMapping("/{fileId}")
    public ResponseEntity<String> deleteFile(@PathVariable String fileId,
                                             Authentication authentication) throws Exception {

        String username = authentication.getName();

        service.deleteFile(fileId, username);

        return ResponseEntity.ok("File deleted successfully");
    }
}