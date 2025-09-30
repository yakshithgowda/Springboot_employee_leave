package com.example.leaveapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.leaveapp.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> { }
