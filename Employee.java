package com.employee.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "employee",
       uniqueConstraints = @UniqueConstraint(columnNames = "email"))
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String department;

    private BigDecimal salary;

    
    @Column(nullable = false)
    private String status;

    
    public Long getId() { 
    	return id; 
    	}
    public void setId(Long id) { 
    	this.id = id;
    	}

    public String getName() {
    	return name; 
    	}
    public void setName(String name) {
    	this.name = name;
    	}

    public String getEmail() { 
    	return email; 
    	}
    public void setEmail(String email) { 
    	this.email = email;
    	}

    public String getDepartment() { 
    	return department; 
    	}
    public void setDepartment(String department) {
    	this.department = department; 
    	}

    public BigDecimal getSalary() { 
    	return salary; 
    	}
    public void setSalary(BigDecimal salary) {
    	this.salary = salary;
    	}

    public String getStatus() { 
    	return status;
    	}
    public void setStatus(String status) 
    { 
    	this.status = status; 
    	}
}
