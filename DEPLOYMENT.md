# Secure File Upload Management System - Deployment Instructions

## 1. Introduction

This document explains how to deploy and run the Secure File Upload Management System.

---

# 2. Software Requirements

Install the following software before running the project.

* Java 17
* IntelliJ IDEA
* Maven
* MySQL Server 8.x
* Postman
* Git 

---

# 3. Project Requirements

The project is developed using:

* Spring Boot
* Spring Security
* Spring Data JPA
* MySQL
* JWT Authentication
* Swagger
* Maven

---

# 4. Clone/Open Project

Open IntelliJ IDEA.

Select:


# 5. Create Database

Open MySQL Workbench.

Execute:

```sql
CREATE DATABASE secure_file_db;
```

---

# 6. Configure application.properties

Open:

```text
src/main/resources/application.properties
```

Update the database configuration.

```properties
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/secure_file_db
spring.datasource.username=root
spring.datasource.password=mysql

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB

file.upload-dir=uploads

jwt.secret=securefileuploadsecretkeysecurefileuploadsecretkey
jwt.expiration=3600000
```


---

# 7. Install Maven Dependencies

Right-click on:

```text
pom.xml
```

Click:

```text
Maven → Reload Project
```

Wait until all dependencies are downloaded.

---

# 8. Run Application

Open:

```text
SecureFileUploadApplication.java
```

Click **Run**.

The application starts on:

```text
http://localhost:8080
```

Console should display:

```text
Started SecureFileUploadApplication
```

---

# 9. Open Swagger

Open browser.

Navigate to:



# 10. API Testing Order

Test the APIs in the following order.

### Step 1

Create ADMIN Role

```text
POST /api/roles
```

### Step 2

Create USER Role

```text
POST /api/roles
```

### Step 3

Create Admin User

```text
POST /api/users
```

### Step 4

Create Normal User

```text
POST /api/users
```

### Step 5

Assign ADMIN Role

```text
POST /api/user-roles/assign
```

### Step 6

Assign USER Role

```text
POST /api/user-roles/assign
```

### Step 7

Login as ADMIN

```text
POST /api/auth/login
```

### Step 8

Login as USER

```text
POST /api/auth/login
```

### Step 9

Upload File

```text
POST /api/files/upload
```

### Step 10

Download File

```text
GET /api/files/{fileId}
```

### Step 11

Generate Temporary Download Link

```text
GET /api/files/temp-link/{fileId}
```

### Step 12

View Audit Logs

```text
GET /api/audit-logs
```

### Step 13

Delete File

```text
DELETE /api/files/{fileId}
```

---

# 11. Security

Authentication uses JWT.

Authorization Rules:

## ADMIN

* Upload files
* Download files
* Delete files
* View audit logs
* Manage users
* Manage roles

## USER

* Login
* Download files
* View files

---

# 12. Upload Validation

The application validates:

* Empty file
* Maximum file size
* MIME type
* File extension
* Duplicate file upload

Allowed Extensions:

* PDF
* PNG
* JPG
* JPEG

Maximum File Size:

```text
10 MB
```

---

# 13. Encryption

Files are encrypted before storing.

Algorithm:

```text
AES Encryption
```

Files are decrypted during download.

---

# 14. Database Tables

The following tables are automatically created by Spring Boot.

* users
* roles
* user_roles
* file_metadata
* audit_logs

---

# 15. Build Project

Execute:

```bash
mvn clean install
```

The project builds successfully.

---

# 16. Run JAR File

Execute:

```bash
java -jar target/secure-file-upload-0.0.1-SNAPSHOT.jar
```

---

# 17. Deployment Verification Checklist

* Spring Boot application started successfully.
* MySQL connected successfully.
* JWT login working.
* Upload API working.
* Download API working.
* Delete API working.
* Audit log working.
* Swagger working.
* Role-based authorization working.

---

# 18. Conclusion

The Secure File Upload Management System is successfully deployed and ready for use. The application provides secure authentication, authorization, encrypted file storage, validation, audit logging, and role-based access control.
