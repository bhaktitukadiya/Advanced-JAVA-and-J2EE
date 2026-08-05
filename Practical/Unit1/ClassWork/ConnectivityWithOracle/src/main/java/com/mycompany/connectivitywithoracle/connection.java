/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.connectivitywithoracle;

import java.sql.*;

public class connection {
    public static void main(String[] args) {

        try {

            Class.forName("oracle.jdbc.OracleDriver");

            Connection con = DriverManager.getConnection(
                "jdbc:oracle:thin:@//localhost:1521/ORCLPDB",
                "system",
                "bhakti233"
            );

            System.out.println("Connected Successfully");

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
