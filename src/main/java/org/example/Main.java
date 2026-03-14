package org.example;
//

import org.example.view.View;

////import com.learninglogfinal.model.DbConnection;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        try {
//            System.out.println("Testing database connection...");
//
//            Connection connection = DbConnection.getConnection();
//
//            if (connection != null) {
//                System.out.println("Connected to MySQL successfully!");
//                connection.close();
//            }
//
//        } catch (Exception e) {
//            System.out.println("Connection failed!");
//            e.printStackTrace();
//        }
//    }
//}
//class DbConnection {
//
//    // Database URL, username, password
//    private static final String URL =
//            "jdbc:mysql://localhost:3306/learninglogs?useSSL=false&serverTimezone=UTC";
//    private static final String USER = "root";
//    private static final String PASS = "1234";
//
//    // Get database connection
//    public static Connection getConnection() throws SQLException {
//        return DriverManager.getConnection(URL, USER, PASS);
//    }
//}
public  class Main{
    public static void main(String[] args) {
        View viewObj = new View();
        viewObj.startProgram();
    }
}
