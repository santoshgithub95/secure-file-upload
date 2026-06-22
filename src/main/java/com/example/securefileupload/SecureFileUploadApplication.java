package com.example.securefileupload;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class SecureFileUploadApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecureFileUploadApplication.class, args);
    }
}