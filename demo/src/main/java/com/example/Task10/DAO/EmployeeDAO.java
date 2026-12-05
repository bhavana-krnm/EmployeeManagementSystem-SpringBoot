package com.example.Task10.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.Task10.Model.Employee;
import com.example.Task10.Repository.EmployeeRepository;

@Component 
public class EmployeeDAO {
    
    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository){
        this.repository=repository;
    }

    public Employee saveEmp(Employee employees){
        return repository.save(employees);
    }

    public List<Employee> getAllEmp(){
        return repository.findAll();
    }

    public Employee getEmpById(long employeeId){
        return repository.findById(employeeId).orElseThrow();
    }

    public Employee updateEmp(long employeeId, Employee employees){
        Employee oldData=repository.findById(employeeId).orElseThrow();
        oldData.setEmployeeName(employees.getEmployeeName());
        oldData.setEmail(employees.getEmail());
        oldData.setDesignation(employees.getDesignation());
        oldData.setDepartment(employees.getDepartment());
        oldData.setSalary(employees.getSalary());
        oldData.setJoiningDate(employees.getJoiningDate());

        return repository.save(oldData);
    }

    public void deleteEmp(long employeeId){
        repository.deleteById(employeeId);
    }

}
