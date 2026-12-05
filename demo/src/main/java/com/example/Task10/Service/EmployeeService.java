package com.example.Task10.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Task10.DAO.EmployeeDAO;
import com.example.Task10.Model.Employee;

@Service
public class EmployeeService {
    
    private final EmployeeDAO dao;
     
    public EmployeeService(EmployeeDAO dao){
        this.dao=dao;
    }

    public Employee addEmployee(Employee employees){
        return dao.saveEmp(employees);
    }

    public List<Employee> getAllEmployees(){
        return dao.getAllEmp();
    }

    public Employee getEmployeeById(long employeeId){
        return dao.getEmpById(employeeId);
    }

    public Employee updateEmployee(long employeeId, Employee employees){
        return dao.updateEmp(employeeId, employees);
    }

    public void deleteEmployee(long employeeId){
        dao.deleteEmp(employeeId);
    }
}
