package com.myapp.db;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * DBConnection.java
 * ------------------
 * Returns a MySQL connection.
 * ✅ Update the URL, USER, and PASSWORD below to match your MySQL setup.
 */
public class DBConnection {

private static final String URL = "jdbc:mysql://localhost:3306/myapp?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";    private static final String USER = "root";          // ← your MySQL username
    private static final String PASS = "root"; // ← your MySQL password

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
