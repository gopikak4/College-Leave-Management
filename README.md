# 🎓 College Leave Management System
> Java · Spring Boot · MySQL · Thymeleaf · Spring Security

A full-stack web application for managing student leave applications with role-based access for Students, Faculty, and Admins.

---

## Features

| Role | Capabilities |
|------|-------------|
| **Student** | Register, apply for leave, view application history & status |
| **Faculty** | View pending applications, approve/reject with comments |
| **Admin** | Full access — all applications, all users, approve/reject |

- Secure login with Spring Security + BCrypt password hashing
- Role-based route protection (`/student/**`, `/faculty/**`, `/admin/**`)
- MySQL database with JPA/Hibernate auto schema creation
- Responsive Thymeleaf UI with status badges and stats dashboard
- Leave types: Medical, Personal, Academic, Emergency, Other
- Leave status tracking: Pending → Approved / Rejected

---

## Quick Start

### 1. Setup MySQL
```sql
CREATE DATABASE leave_db;
```

### 2. Configure DB credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Build & Run
```bash
mvn spring-boot:run
```

Then open **http://localhost:8080**

### 4. Demo Accounts (auto-seeded)

| Username | Password | Role |
|----------|----------|------|
| `admin` | `admin123` | Admin |
| `faculty1` | `faculty123` | Faculty |
| `student1` | `student123` | Student |

---

## Project Structure

```
college_leave_management/
├── pom.xml
└── src/main/
    ├── java/com/leave/
    │   ├── LeaveManagementApplication.java   # Main + data seeder
    │   ├── config/SecurityConfig.java        # Spring Security rules
    │   ├── controller/
    │   │   ├── AuthController.java           # Login, register, dashboard redirect
    │   │   ├── StudentController.java        # Apply leave, view history
    │   │   ├── FacultyController.java        # Review applications
    │   │   └── AdminController.java          # Full admin access
    │   ├── service/
    │   │   ├── LeaveService.java             # Business logic
    │   │   ├── UserService.java              # User registration
    │   │   └── CustomUserDetailsService.java # Spring Security integration
    │   ├── model/
    │   │   ├── User.java                     # User entity (Student/Faculty/Admin)
    │   │   └── LeaveApplication.java         # Leave application entity
    │   ├── repository/
    │   │   ├── UserRepository.java
    │   │   └── LeaveApplicationRepository.java
    │   └── dto/
    │       ├── LeaveApplicationRequest.java
    │       └── ReviewRequest.java
    └── resources/
        ├── application.properties
        └── templates/
            ├── login.html
            ├── register.html
            ├── student/  (dashboard, apply, history)
            ├── faculty/  (dashboard, applications)
            └── admin/    (dashboard, applications, users)
```
