/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mysqlconnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author Welcome
 */
public class InsertQuery {
    
    public static void main(String[] args) {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost:3306/iks", "root", "");
            Statement st=cn.createStatement();
            
            Scanner sc=new Scanner(System.in);
            
            System.out.println("Enter Iks Term Field");
            String Name=sc.next();
            
            String sql="INSERT INTO iks_terms VALUES(null,'"+Name+"')";
            
            int no=st.executeUpdate(sql);
            
            if(no>0)
            {
                System.out.println("1 Row Inserted");
            }
            else
            {
                System.out.println("Error");
            }
            
        }
        catch(Exception e)
        {
            System.out.println("EXCEPTIION : "+e.toString());
        }
    }
    
}
