package com.leave.dto;

import com.leave.model.LeaveApplication.Status;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/** DTO for faculty/admin reviewing a leave application. */
@Data
public class ReviewRequest {

    @NotNull
    private Long applicationId;

    @NotNull
    private Status status;   // APPROVED or REJECTED

    private String comment;
}
