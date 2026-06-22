package com.example.securefileupload.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request,
                       HttpServletResponse response,
                       AccessDeniedException accessDeniedException)
            throws IOException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String message = "Access denied";

        if (request.getRequestURI().contains("/api/files/upload")) {
            message = "User cannot upload files. User can only view/download data. Only ADMIN can upload files.";
        } else if (request.getRequestURI().contains("/api/audit-logs")) {
            message = "User cannot view audit logs. Only ADMIN can view audit logs.";
        }

        String json = """
                {
                  "status": 403,
                  "error": "Access Denied",
                  "message": "%s",
                  "path": "%s"
                }
                """.formatted(message, request.getRequestURI());

        response.getWriter().write(json);
    }
}