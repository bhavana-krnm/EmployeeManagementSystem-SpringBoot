package com.example.Task10.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Task10.Model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
    
}
