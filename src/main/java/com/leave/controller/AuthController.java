package com.leave.controller;

import com.leave.model.User;
import com.leave.service.LeaveService;
import com.leave.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final UserService userService;
    private final LeaveService leaveService;

    public AuthController(UserService userService, LeaveService leaveService) {
        this.userService  = userService;
        this.leaveService = leaveService;
    }

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            Model model) {
        if (error  != null) model.addAttribute("error",  "Invalid username or password.");
        if (logout != null) model.addAttribute("logout", "You have been logged out.");
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String fullName,
                           @RequestParam String email,
                           @RequestParam String role,
                           @RequestParam String department,
                           Model model) {
        try {
            userService.register(username, password, fullName, email,
                    User.Role.valueOf(role.toUpperCase()), department);
            return "redirect:/login?registered=true";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        User user = leaveService.currentUser();
        model.addAttribute("user", user);
        model.addAttribute("stats", leaveService.stats());
        return switch (user.getRole()) {
            case STUDENT -> "redirect:/student/dashboard";
            case FACULTY -> "redirect:/faculty/dashboard";
            case ADMIN   -> "redirect:/admin/dashboard";
        };
    }
}
