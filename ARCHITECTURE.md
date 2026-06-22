# Secure File Upload Management System - Architecture Documentation

# 1. Project Overview

The Secure File Upload Management System is developed using Spring Boot. The application provides secure file upload and download functionality with JWT authentication, role-based authorization, AES encryption, audit logging, and file validation.

The system supports two types of users:

* **ADMIN**

    * Upload files
    * Download files
    * Delete files
    * View audit logs
    * Manage users
    * Manage roles

* **USER**

    * Login
    * View and download files only

---

# 2. System Architecture

```
                 Client / Postman 
                          |
                          |
                          V
           
                 |   Controller     |
              
                          |
                          |
                          V
                
                 |     Service      |
                 
                          |
        
        |                 |                  |
        V                 V                  V
  Validation Layer   Storage Layer     Audit Layer
        |                 |                  |
        
                          |
                          V
            
                 |   Repository     |
              
                          |
                          |
                          V
                     MySQL Database

               Encrypted Files → uploads/
```

---

# 3. Project Structure

```
com.example.securefileupload

├── audit
│      AuditService.java
│
├── config
│      SecurityConfig.java
│      SwaggerConfig.java
│
├── controller
│      AuthController.java
│      FileController.java
│      UserController.java
│      RoleController.java
│      UserRoleController.java
│      AuditLogController.java
│
├── dto
│      LoginRequest.java
│      LoginResponse.java
│      DownloadUrlResponse.java
│
├── entity
│      AppUser.java
│      Role.java
│      UserRole.java
│      FileMetadata.java
│      AuditLog.java
│
├── repository
│      AppUserRepository.java
│      RoleRepository.java
│      UserRoleRepository.java
│      FileMetadataRepository.java
│      AuditLogRepository.java
│
├── security
│      JwtFilter.java
│      JwtUtil.java
│      CustomAccessDeniedHandler.java
│
├── service
│      FileService.java
│      AsyncFileProcessingService.java
│      MalwareScanService.java
│      RateLimitService.java
│
├── storage
│      FileStorageService.java
│
├── util
│      EncryptionUtil.java
│
├── validation
│      FileValidator.java
│
└── SecureFileUploadApplication.java
```

---

# 4. Modules

## Authentication Module

* User login
* JWT token generation
* JWT validation
* Spring Security authentication

## User Management Module

* Create user
* View users
* User login

## Role Management Module

* Create ADMIN role
* Create USER role
* View roles

## User Role Mapping Module

Maps users with roles.

Example:

```
admin  → ADMIN
santosh → USER
```

## File Upload Module

Features:

* Upload files
* Generate unique file ID
* Store metadata in database
* Encrypt file before storing
* Store encrypted file in uploads folder

## File Validation Module

Validation performed:

* Empty file validation
* Maximum file size validation
* MIME type validation
* File extension validation
* Duplicate file validation

Allowed file types:

* PDF
* PNG
* JPG
* JPEG

## Storage Module

Responsibilities:

* Save encrypted files
* Read encrypted files
* Delete files

## Audit Module

Audit log records:

* Upload
* Download
* Delete

## Async Processing

After file upload:

* Async processing starts
* Malware scan hook executes

---

# 5. Security

The application uses JWT authentication.

Flow:

```
User Login
      |
      V
JWT Token Generated
      |
      V
Authorization Header
      |
      V
JwtFilter
      |
      V
Role Validation
      |
      V
Access Granted / Access Denied
```

Authorization Rules:

ADMIN

* Upload
* Download
* Delete
* Audit Logs

USER

* Download
* View Files

---

# 6. Database Tables

## users

* id
* username
* email
* password

## roles

* id
* role_name

## user_roles

* id
* user_id
* username
* role_id
* role_name

## file_metadata

* id
* file_id
* original_file_name
* stored_file_name
* file_type
* file_size
* file_path
* uploaded_by
* uploaded_at

## audit_logs

* id
* file_id
* action
* username
* action_time

---

# 7. Advantages

* Secure authentication using JWT
* Role-based authorization
* AES encrypted file storage
* Duplicate file prevention
* File validation
* Audit logging
* Asynchronous processing
* Clean layered architecture
* Easy maintenance

---

# 8. Conclusion

The Secure File Upload Management System provides a secure and scalable solution for uploading, downloading, deleting, and managing files. The application follows Spring Boot best practices using layered architecture, JWT authentication, role-based authorization, encryption, validation, and audit logging.
