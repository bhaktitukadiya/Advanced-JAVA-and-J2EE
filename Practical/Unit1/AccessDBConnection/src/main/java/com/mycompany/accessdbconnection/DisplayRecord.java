package com.mycompany.accessdbconnection;

import java.sql.*;

public class DisplayRecord {

    public static void main(String[] args) {

        try {

             String path="D:\\BCA\\Sem-5\\JavaAdvance\\iks.accdb";
        String url="jdbc:ucanaccess://"+path;
        
        Connection cn=DriverManager.getConnection(url);

            Statement st = cn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM iks_terms");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("term_id") + " " +
                    rs.getString("term_name")
                );
            }

            cn.close();

        } catch (Exception e) {
            System.out.println("Exception :"+e.toString());
        }

    }
}