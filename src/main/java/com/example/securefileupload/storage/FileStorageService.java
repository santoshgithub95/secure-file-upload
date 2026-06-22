package com.example.securefileupload.storage;

import com.example.securefileupload.util.EncryptionUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class FileStorageService {

    private final EncryptionUtil encryptionUtil;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public FileStorageService(EncryptionUtil encryptionUtil) {
        this.encryptionUtil = encryptionUtil;
    }

    public Path saveEncryptedFile(MultipartFile file, String storedFileName) throws Exception {

        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(storedFileName);

        byte[] encryptedData = encryptionUtil.encrypt(file.getBytes());

        Files.write(filePath, encryptedData);

        return filePath;
    }

    public byte[] readDecryptedFile(String filePath) throws Exception {

        byte[] encryptedData = Files.readAllBytes(Path.of(filePath));

        return encryptionUtil.decrypt(encryptedData);
    }

    public void deleteFile(String filePath) throws Exception {

        Files.deleteIfExists(Path.of(filePath));
    }
}