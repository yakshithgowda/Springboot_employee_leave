package com.example.leaveapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.leaveapp.model.Employee;
import com.example.leaveapp.model.LeaveRequest;
import com.example.leaveapp.repository.EmployeeRepository;
import com.example.leaveapp.repository.LeaveRequestRepository;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepo;

    @Autowired
    private LeaveRequestRepository leaveRepo;

    // Add Employee
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee emp) {
        return employeeRepo.save(emp);
    }

    // Get All Employees
    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return employeeRepo.findAll();
    }

    // Get Employee by ID
    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    // Delete Employee by ID
    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        Employee emp = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // Delete all leave requests of this employee first
        List<LeaveRequest> leaves = leaveRepo.findByEmployeeId(id);
        leaveRepo.deleteAll(leaves);

        // Delete employee
        employeeRepo.delete(emp);
        return "Employee with ID " + id + " deleted successfully";
    }

    // Add Leave Request for an Employee
    @PostMapping("/leave")
    public LeaveRequest addLeave(@RequestParam Long employeeId, @RequestBody LeaveRequest leave) {
        Employee emp = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        leave.setEmployee(emp);
        leave.setStatus(LeaveRequest.Status.PENDING);
        return leaveRepo.save(leave);
    }

    // Get All Leave Requests
    @GetMapping("/leave")
    public List<LeaveRequest> getLeaves() {
        return leaveRepo.findAll();
    }

    // Get Leaves by Employee ID
    @GetMapping("/employees/{id}/leaves")
    public List<LeaveRequest> getLeavesByEmployee(@PathVariable Long id) {
        return leaveRepo.findByEmployeeId(id);
    }

    // Update Leave Status (Approve/Reject)
    @PutMapping("/leave/{id}/status")
    public LeaveRequest updateLeaveStatus(@PathVariable Long id, @RequestParam LeaveRequest.Status status) {
        LeaveRequest leave = leaveRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));
        leave.setStatus(status);
        return leaveRepo.save(leave);
    }
}
