package com.leave.controller;

import com.leave.dto.LeaveApplicationRequest;
import com.leave.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/student")
public class StudentController {

    private final LeaveService leaveService;

    public StudentController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("user", leaveService.currentUser());
        model.addAttribute("applications", leaveService.myApplications());
        model.addAttribute("stats", leaveService.stats());
        return "student/dashboard";
    }

    @GetMapping("/apply")
    public String applyForm(Model model) {
        model.addAttribute("leaveRequest", new LeaveApplicationRequest());
        return "student/apply";
    }

    @PostMapping("/apply")
    public String submitApplication(@Valid @ModelAttribute("leaveRequest") LeaveApplicationRequest req,
                                    BindingResult result,
                                    RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) return "student/apply";
        try {
            leaveService.apply(req);
            redirectAttrs.addFlashAttribute("success", "Leave application submitted successfully!");
        } catch (Exception e) {
            redirectAttrs.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/student/dashboard";
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("applications", leaveService.myApplications());
        model.addAttribute("user", leaveService.currentUser());
        return "student/history";
    }
}
