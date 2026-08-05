/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mysqlconnectivity;

/**
 *
 * @author Welcome
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class PreparedStatementInsert {
    public static void main(String[] args) {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/iks","root","");
            
            String sql="INSERT INTO iks_terms VALUES(?,?)";
            PreparedStatement pst=cn.prepareCall(sql);
            
            pst.setString(1, null);
            pst.setString(2, "Arjun");
            
            int no=pst.executeUpdate();
            
            if(no>0)
            {
                System.out.println("1 Row Inserted");
            }
            else
            {
                System.out.println(" Fail...........");
            }
        }
        catch(Exception e)
        {
            System.out.println(" Exception : "+e.toString());
        }
    }
    
}
