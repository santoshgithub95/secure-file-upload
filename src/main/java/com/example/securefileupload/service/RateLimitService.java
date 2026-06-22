package com.example.securefileupload.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class RateLimitService {

    private final Map<String, List<LocalDateTime>> uploadRequests = new HashMap<>();

    public void checkUploadLimit(String username) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneMinuteBefore = now.minusMinutes(1);

        uploadRequests.putIfAbsent(username, new ArrayList<>());

        List<LocalDateTime> userRequests = uploadRequests.get(username);

        userRequests.removeIf(time -> time.isBefore(oneMinuteBefore));

        if (userRequests.size() >= 5) {
            throw new RuntimeException("Too many upload requests. Please try again later.");
        }

        userRequests.add(now);
    }
}