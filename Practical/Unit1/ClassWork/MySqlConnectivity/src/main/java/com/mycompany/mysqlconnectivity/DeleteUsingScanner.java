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
public class DeleteUsingScanner {
    public static void main(String[] args) {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn=DriverManager.getConnection("jdbc:MySql://localhost:3306/iks", "root", "");
            Statement st=cn.createStatement();
            Scanner sc=new Scanner(System.in);
            
            System.out.print("Enter Id That You Wanr To Delete : ");
            int Id=sc.nextInt();
            
            String sql="DELETE FROM iks_terms WHERE term_id="+Id;
            
            int no=st.executeUpdate(sql);
            
            if(no>0)
            {
                System.out.println("1 Row Deleted..........");
            }
            else
            {
                System.out.println("Error....");
            }            
        }
        catch(Exception e)
        {
            System.out.println(" Exception :"+e.toString());
        }
    }
}
