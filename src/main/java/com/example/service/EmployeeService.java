package com.example.service;

import com.example.entity.Employee;

import java.util.List;

public interface EmployeeService {
    public List<Employee> getEmployees();
    public boolean addEmployee(Employee employee);
    public boolean updateEmployee(int id, Employee employee);
    public boolean deleteEmployee(int id);
}
