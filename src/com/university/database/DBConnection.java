package com.university.database;

import java.sql.Connection; // 1
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Database connection parameters
    private static final String URL = "jdbc:mysql://localhost:3306/university";
    private static final String USER = "root"; 
    private static final String PASSWORD = "Corkdog69@1381"; 
    static { // 2
        try {
            // Load MySQL Connector/J driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        }
    }
    // 3
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
} 