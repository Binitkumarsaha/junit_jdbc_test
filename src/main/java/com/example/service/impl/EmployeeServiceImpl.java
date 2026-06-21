package com.example.service.impl;

import com.example.config.Utility;
import com.example.entity.Employee;
import com.example.service.EmployeeService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService {


    @Override
    public List<Employee> getEmployees() {
        /*
        1. Create a connection object from utility class
        2. Create a Statement object from the connection object
        3.From the statement object run the executeQuery() method and in the parameter supply the select query
        4.Step 3 will return a result set object
        5.Now create a ArrayList and store all the result set objects in ArrayList and return the ArrayList.
         */
        List<Employee> employees = new ArrayList<>();
        try{
        Connection con = Utility.connect();

            Statement st= con.createStatement();
            ResultSet rs =st.executeQuery("select * from binit");

            while(rs.next()){
                Employee employee = new Employee();
                employee.setEmpNo(rs.getInt("employeenumber"));
                employee.setFirstName(rs.getString("firstname"));
                employee.setEmail(rs.getString("email"));
                employees.add(employee);
            }
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        return employees;

    }

    @Override
    public boolean addEmployee(Employee employee) {
        boolean status = false;
        try{
            Connection con = Utility.connect();
            con.setAutoCommit(false);


            PreparedStatement ps = con.prepareStatement("insert into binit values(?,?,?)");
            ps.setInt(1, employee.getEmpNo());

            ps.setString(2, employee.getFirstName());
            ps.setString(3, employee.getEmail());
            int value = ps.executeUpdate();
            if (value == 1) {

                status = true;
                con.commit();
            }
            else {
                status = false;
                con.rollback();
            }

        }
        catch(SQLException e){
            IO.println(e.getMessage());
        }
        return status;
    }

    @Override
    public boolean updateEmployee(int id, Employee employee) {

        boolean status =false;
        try {
            Connection con = Utility.connect();
            con.setAutoCommit(false);
            PreparedStatement ps =  con.prepareStatement("update binit set firstname=?, email= ? where employeenumber=?");
            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getEmail());
            ps.setInt(3, id);
            int value = ps.executeUpdate();
            if (value == 1) {

                status = true;

                con.commit();


            }
            else {
                status = false;
                con.rollback();
            }
        }
        catch (SQLException e){
            IO.println(e.getMessage());
        }
        return status;
    }

    @Override
    public boolean deleteEmployee(int id) {
        boolean status =false;
        try {
            Connection con = Utility.connect();
            con.setAutoCommit(false);
            PreparedStatement ps =  con.prepareStatement("delete from binit where employeenumber=?");
            ps.setInt(1, id);
            int value = ps.executeUpdate();
            if (value == 1) {

                status = true;

                con.commit();


            }
            else {
                status = false;
                con.rollback();
            }


        }
        catch (SQLException e){
            IO.println(e.getMessage());
        }
        return status;
    }
}
