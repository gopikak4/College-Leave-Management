package com.leave.service;

import com.leave.dto.LeaveApplicationRequest;
import com.leave.dto.ReviewRequest;
import com.leave.model.LeaveApplication;
import com.leave.model.LeaveApplication.Status;
import com.leave.model.User;
import com.leave.repository.LeaveApplicationRepository;
import com.leave.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class LeaveService {

    private final LeaveApplicationRepository leaveRepo;
    private final UserRepository userRepo;

    public LeaveService(LeaveApplicationRepository leaveRepo, UserRepository userRepo) {
        this.leaveRepo = leaveRepo;
        this.userRepo  = userRepo;
    }

    // ── Current user helper ───────────────────────────────────────────────────

    public User currentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));
    }

    // ── Student operations ────────────────────────────────────────────────────

    public LeaveApplication apply(LeaveApplicationRequest req) {
        User applicant = currentUser();

        if (req.getEndDate().isBefore(req.getStartDate())) {
            throw new IllegalArgumentException("End date must be on or after start date.");
        }

        LeaveApplication application = LeaveApplication.builder()
                .applicant(applicant)
                .leaveType(req.getLeaveType())
                .startDate(req.getStartDate())
                .endDate(req.getEndDate())
                .reason(req.getReason())
                .status(Status.PENDING)
                .build();

        return leaveRepo.save(application);
    }

    public List<LeaveApplication> myApplications() {
        return leaveRepo.findByApplicantOrderByAppliedAtDesc(currentUser());
    }

    // ── Faculty / Admin operations ────────────────────────────────────────────

    public List<LeaveApplication> pendingApplications() {
        return leaveRepo.findByStatusOrderByAppliedAtDesc(Status.PENDING);
    }

    public List<LeaveApplication> allApplications() {
        return leaveRepo.findAllByOrderByAppliedAtDesc();
    }

    public LeaveApplication review(ReviewRequest req) {
        LeaveApplication app = leaveRepo.findById(req.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Application not found: " + req.getApplicationId()));

        if (app.getStatus() != Status.PENDING) {
            throw new IllegalStateException("Application has already been reviewed.");
        }

        app.setStatus(req.getStatus());
        app.setReviewedBy(currentUser());
        app.setReviewComment(req.getComment());
        app.setReviewedAt(LocalDateTime.now());

        return leaveRepo.save(app);
    }

    // ── Dashboard stats ───────────────────────────────────────────────────────

    public Map<String, Long> stats() {
        return Map.of(
                "total",    leaveRepo.count(),
                "pending",  leaveRepo.countByStatus(Status.PENDING),
                "approved", leaveRepo.countByStatus(Status.APPROVED),
                "rejected", leaveRepo.countByStatus(Status.REJECTED)
        );
    }
}
