package com.example.securitydemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.securitydemo.model.Employee;
import com.example.securitydemo.repository.EmployeeRepository;
import com.example.securitydemo.service.EmployeeService;

@RestController
@PreAuthorize("hasRole('USER')")
@RequestMapping("/Employee")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    
    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/getById/{id}")
    public Employee getbyId(@PathVariable int id){
        return employeeService.getEmployeeByid(id);
    }

    @GetMapping("/getAll")
    public List<Employee> getAll(){
        return employeeRepository.findAll();
    }
}
