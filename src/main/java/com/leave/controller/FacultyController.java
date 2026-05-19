package com.leave.controller;

import com.leave.dto.ReviewRequest;
import com.leave.service.LeaveService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/faculty")
public class FacultyController {

    private final LeaveService leaveService;

    public FacultyController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("user", leaveService.currentUser());
        model.addAttribute("pending", leaveService.pendingApplications());
        model.addAttribute("stats", leaveService.stats());
        return "faculty/dashboard";
    }

    @GetMapping("/applications")
    public String allApplications(Model model) {
        model.addAttribute("applications", leaveService.allApplications());
        model.addAttribute("user", leaveService.currentUser());
        return "faculty/applications";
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
        return "redirect:/faculty/dashboard";
    }
}
