package com.leave.controller;

import com.leave.dto.ReviewRequest;
import com.leave.service.LeaveService;
import com.leave.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final LeaveService leaveService;
    private final UserService  userService;

    public AdminController(LeaveService leaveService, UserService userService) {
        this.leaveService = leaveService;
        this.userService  = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("user", leaveService.currentUser());
        model.addAttribute("stats", leaveService.stats());
        model.addAttribute("pending", leaveService.pendingApplications());
        model.addAttribute("totalUsers", userService.allUsers().size());
        return "admin/dashboard";
    }

    @GetMapping("/applications")
    public String allApplications(Model model) {
        model.addAttribute("applications", leaveService.allApplications());
        model.addAttribute("user", leaveService.currentUser());
        return "admin/applications";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userService.allUsers());
        model.addAttribute("user", leaveService.currentUser());
        return "admin/users";
    }

    @PostMapping("/review")
    public String review(@ModelAttribute ReviewRequest req,
                         RedirectAttributes redirectAttrs) {
        try {
            leaveService.review(req);
            redirectAttrs.addFlashAttribute("success",
                    "Application " + req.getStatus().toString().toLowerCase() + " successfully.");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }
}
