package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Utility {
    public static Connection connect(){
        String url = "jdbc:mysql://localhost:3306/classicmodels";
        String username = "root";
        String password = "root";
        Connection conn=null;
        try{
            conn = DriverManager.getConnection(url,username,password);
        }
        catch(SQLException e){
            IO.println("error is "+ e.getMessage());

        }
        return conn;
    }
}
