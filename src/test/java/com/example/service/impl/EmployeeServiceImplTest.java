package com.example.service.impl;

import com.example.entity.Employee;
import com.example.service.EmployeeService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceImplTest {
    @Test
    void getEmployee() {
        EmployeeServiceImpl employeeService = new EmployeeServiceImpl();
        List<Employee> le = employeeService.getEmployees();
        int noEmp = le.size();
        assertEquals(noEmp, 23);
    }
    @Test
    void createEmployee() {
        EmployeeService employeeService = new EmployeeServiceImpl();
        boolean value = employeeService.addEmployee(new Employee(100,"amitava","a@gmail.com"));
        assertTrue(value);

    }
    @Test
    void updateEmployee() {
        EmployeeService employeeService = new EmployeeServiceImpl();
        boolean value = employeeService.updateEmployee(100,new Employee(100,"amitavaChatterjee","ac@gmail.com"));
        assertTrue(value);

    }
    @Test
    void deleteEmployee() {
        EmployeeService employeeService = new EmployeeServiceImpl();
        boolean value = employeeService.deleteEmployee(100);
        assertTrue(value);

    }


}