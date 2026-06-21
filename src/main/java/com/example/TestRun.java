package com.example;

import com.example.config.Utility;
import com.example.entity.Employee;
import com.example.service.impl.EmployeeServiceImpl;

import java.sql.Connection;
import java.util.List;

public class TestRun {
    static void main() {
        //Connection con=Utility.connect();
        //IO.println(con);
        EmployeeServiceImpl employeeService = new EmployeeServiceImpl();
        List<Employee> le = employeeService.getEmployees();
        int noEmp = le.size();
        System.out.println(noEmp);

    }
}
