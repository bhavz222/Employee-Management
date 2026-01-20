package com.employee.service;



import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    
    public Employee addEmployee(Employee employee) {

        if (repository.findByEmail(employee.getEmail()) != null) {
            throw new RuntimeException("Email already exists!");
        }

        employee.setStatus("ACTIVE");
        return repository.save(employee);
    }

    
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    
    public List<Employee> getActiveEmployees() {
        return repository.findByStatus("ACTIVE");
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee existing = getEmployeeById(id);

       
        Employee emailOwner = repository.findByEmail(updatedEmployee.getEmail());

        if (emailOwner != null && !emailOwner.getId().equals(id)) {
            throw new RuntimeException("Email already exists for another employee!");
        }

       
        existing.setName(updatedEmployee.getName());
        existing.setEmail(updatedEmployee.getEmail());
        existing.setDepartment(updatedEmployee.getDepartment());
        existing.setSalary(updatedEmployee.getSalary());

        return repository.save(existing);
    }

    

 
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeById(id);
        employee.setStatus("INACTIVE");
        repository.save(employee);
    }
}
