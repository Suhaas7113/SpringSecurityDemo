package com.example.securitydemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.securitydemo.Exception.RequestNotFoundException;
import com.example.securitydemo.model.Address;
import com.example.securitydemo.model.Employee;
import com.example.securitydemo.repository.AddressRepository;
import com.example.securitydemo.repository.EmployeeRepository;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AddressRepository addressRepository;

    public Employee getEmployeeByid(int id){
        return employeeRepository.findById(id).orElseThrow(() -> new RequestNotFoundException("Id not found"));
    }

    public Employee createEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public String deleteEmployee(int id){
        if(!employeeRepository.existsById(id)){
            throw new RequestNotFoundException("Id not found");
        }
        employeeRepository.deleteById(id);
        return "Employee with id : "+id+" deleted";
    }

    public Employee updatEmployee(int id, Employee employee){

        Employee result = employeeRepository.findById(id).orElseThrow(() -> new RequestNotFoundException("Id not found"));

        result.setName(employee.getName());
        result.setDesignation(employee.getDesignation());

        if(employee.getAddress() != null){
            Address newAddress = employee.getAddress();

            if(newAddress.getId() != 0){
                Address existingAddress = addressRepository.findById(newAddress.getId()).orElseThrow(() -> new RequestNotFoundException("Address not found"));
                result.setAddress(existingAddress);
            }else{
                Address address = result.getAddress();

                if(address == null){
                    address = new Address();
                }
                address.setCity(newAddress.getCity());
                address.setState(newAddress.getState());

                addressRepository.save(address);

                result.setAddress(address);
            }

        }
        return employeeRepository.save(result);
        
    }
}
