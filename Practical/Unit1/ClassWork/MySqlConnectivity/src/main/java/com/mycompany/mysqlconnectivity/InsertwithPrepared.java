/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mysqlconnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;
import java.sql.PreparedStatement;
/**
 *
 * @author Welcome
 */
public class InsertwithPrepared {
    public static void main(String[] args) {
        try
        {
           Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/iks", "root", "");
            
            Scanner sc=new Scanner(System.in);
            
            System.out.println("Enter Term Name :");
            String name=sc.next();
            
            String sql="INSERT INTO iks_terms(`term_field`)VALUES(?)";
            
            PreparedStatement pst=cn.prepareStatement(sql);
            
            pst.setString(1, name);
            
            int no=pst.executeUpdate();
            
            if(no>0)
            {
                System.out.println("1 Row Inserted");
            }
            else
            {
                System.out.println("Failed.....");
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception :"+e.toString());
        }
    }
    
}
