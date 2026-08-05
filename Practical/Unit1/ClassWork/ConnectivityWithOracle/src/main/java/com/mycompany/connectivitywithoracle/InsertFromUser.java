/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.connectivitywithoracle;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author Welcome
 */
public class InsertFromUser {
    public static void main(String[] args) {
        try
        {
            Class.forName("oracle.jdbc.OracleDriver");
            
            Connection cn = DriverManager.getConnection(
                    "jdbc:oracle:thin:@//localhost:1521/ORCLPDB", 
                    "system", 
                    "bhakti233"
            );
            Statement st=cn.createStatement();
            Scanner sc=new Scanner(System.in);
            
            System.out.println("Enter Id : ");
            int id=sc.nextInt();
            
            System.out.println("Enter Term Name : ");
            String name=sc.next();
            
            String sql="INSERT INTO iks VALUES('"+id+"','"+name+"')";
            
            int no=st.executeUpdate(sql);
            
            if(no>0)
            {
                System.out.println("1 Row Inserted ");
            }
            else
            {
                System.out.println("Faild....2");
            }
            
        }
        catch(Exception e)
        {
            System.out.println(" Exception : "+e.toString());
        }
    }
    
}
