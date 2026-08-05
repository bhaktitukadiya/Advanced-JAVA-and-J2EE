package com.mycompany.accessdbconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertData {

    public static void main(String[] args) {

        try {
            String path = "D:\\BCA\\Sem-5\\JavaAdvance\\iks.accdb";
            String url = "jdbc:ucanaccess://" + path;

            Connection cn = DriverManager.getConnection(url);
            System.out.println("Connected Successfully");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Term Name: ");
            String termName = sc.nextLine();

            String sql = "INSERT INTO iks_terms (term_name) VALUES (?)";

            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, termName);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Record Inserted Successfully.");
            } else {
                System.out.println("Record Not Inserted.");
            }

            ps.close();
            cn.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}