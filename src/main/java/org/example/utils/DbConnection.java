package org.example.utils;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static String URL = "jdbc:mysql://localhost:3306/learninglogs"; // host
    private static String USER = "root";
    private static String PASSWORD = "1234";

    public static Connection getConnection() throws SQLException {
    Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
    return  conn;
    }
}
