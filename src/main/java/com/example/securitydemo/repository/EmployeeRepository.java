package com.example.securitydemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.securitydemo.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer>{
    
}
