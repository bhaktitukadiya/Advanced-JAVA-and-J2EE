package com.mycompany.assignment1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection cn;

    public static Connection getConnection() {
        try {
            if (cn == null || cn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                cn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/college_db",
                        "root",
                        "");
            }
        } catch (Exception e) {
            System.out.println("Connection Error: " + e);
        }
        return cn;
    }
}