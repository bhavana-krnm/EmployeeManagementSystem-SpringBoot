package com.example.Task10.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task10.Model.Employee;
import com.example.Task10.Service.EmployeeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin (origins = "*")
@RestController 
@RequestMapping ("/api")
public class EmployeeController {
    
    private final EmployeeService service;

    public EmployeeController(EmployeeService service){
        this.service=service;
    }

    @PostMapping("/employees")
    public Employee addEmp(@RequestBody Employee employees) {
        return service.addEmployee(employees);
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployee() {
        return service.getAllEmployees();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployeesById(@PathVariable long employeeId) {
        return service.getEmployeeById(employeeId);
    }

    @PutMapping("employees/{employeeId}")
    public Employee updateEmployees(@PathVariable long employeeId, @RequestBody Employee employees) {
        return service.updateEmployee(employeeId, employees);
    }
    
    @DeleteMapping("/employees/{employeeid}")
    public String deleteEmployeesById(@PathVariable long employeeId){
        try{
            service.deleteEmployee(employeeId);
            return "Deleted Successfully !";
        }
        catch(Exception e){
            return "Error !";
        }
    }
    
}
