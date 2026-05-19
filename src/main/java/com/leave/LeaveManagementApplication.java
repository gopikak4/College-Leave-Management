package com.leave;

import com.leave.model.User;
import com.leave.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LeaveManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(LeaveManagementApplication.class, args);
    }

    /** Seed default admin + demo accounts on first startup. */
    @Bean
    public CommandLineRunner seedData(UserService userService) {
        return args -> {
            try {
                userService.register("admin", "admin123", "System Admin",
                        "admin@college.edu", User.Role.ADMIN, "Administration");
                userService.register("faculty1", "faculty123", "Dr. Priya Nair",
                        "priya@college.edu", User.Role.FACULTY, "Computer Science");
                userService.register("student1", "student123", "Arjun Menon",
                        "arjun@college.edu", User.Role.STUDENT, "CSE-A");
                System.out.println("✅  Demo accounts seeded.");
            } catch (Exception e) {
                System.out.println("ℹ️   Accounts already exist, skipping seed.");
            }
        };
    }
}
