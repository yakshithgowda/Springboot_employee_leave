package com.example.leaveapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.leaveapp.model.LeaveRequest;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {

    // Add this method to fetch leaves by employee ID
    List<LeaveRequest> findByEmployeeId(Long employeeId);
}
