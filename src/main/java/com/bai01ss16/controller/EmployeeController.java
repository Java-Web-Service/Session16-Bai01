package com.bai01ss16.controller;

import com.bai01ss16.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("api/v1/employees")
public class EmployeeController {
    @GetMapping
    public List<Employee> getEmployee() {
        return Arrays.asList (
                new Employee(1L, "Nguyen Cong Huong", 5000.0),
                new Employee(2L, "Nguyen Cong Huong2", 6000.0),
                new Employee(3L, "Nguyen Cong Huong3", 7000.0)
        );
    }
}
