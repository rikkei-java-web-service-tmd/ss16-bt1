package com.rk.bt1.controller;

import com.rk.bt1.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1L, "Nguyen Van A", 5000000.0));
        employees.add(new Employee(2L, "Tran Thi B", 7000000.0));
        employees.add(new Employee(3L, "Le Van C", 9000000.0));
        return employees;
    }
}
