package com.leave.repository;

import com.leave.model.LeaveApplication;
import com.leave.model.LeaveApplication.Status;
import com.leave.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveApplicationRepository extends JpaRepository<LeaveApplication, Long> {

    List<LeaveApplication> findByApplicantOrderByAppliedAtDesc(User applicant);

    List<LeaveApplication> findByStatusOrderByAppliedAtDesc(Status status);

    List<LeaveApplication> findAllByOrderByAppliedAtDesc();

    long countByStatus(Status status);

    long countByApplicant(User applicant);

    @Query("SELECT l FROM LeaveApplication l WHERE l.applicant.department = :dept ORDER BY l.appliedAt DESC")
    List<LeaveApplication> findByDepartment(String dept);
}
