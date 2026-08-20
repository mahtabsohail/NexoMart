/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecomm.models;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author mahtab
 */

public class DbConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/ecomm_project?useSSL=false&serverTimezone=UTC";
    private static final String USERNAME = "your-mysql-username";
    private static final String PASSWORD = "your-mysql-password";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found — add mysql-connector-j to your libraries.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Failed to connect to ecomm_project database.");
            e.printStackTrace();
        }
        return conn;
    }
}
