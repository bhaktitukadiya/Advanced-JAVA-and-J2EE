/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

/**
 *
 * @author Welcome
 */
public class InsertUsingPreparedWithScanner {
    public static void main(String[] args) {
        try
        {
             Connection cn = DBConnection.getConnection();
            
            Scanner sc=new Scanner(System.in);
            
            System.out.println("Enter Name :");
            String nm=sc.next();
            
            System.out.println("ENter City :");
            String ct=sc.next();
            
            System.out.println("Enter Marks :");
            float mrk=sc.nextFloat();
            
            String sql="INSERT INTO student (name,city,marks) VALUES(?,?,?)";
            PreparedStatement pst=cn.prepareStatement(sql);
            
            pst.setString(1, nm);
            pst.setString(2, ct);
            pst.setFloat(3, mrk);
            
            int no=pst.executeUpdate();
            if(no>0)
            {
                System.out.println("Recored Inserted ");
            }
            else
            {
                System.out.println("Fail......");
            }
        }
        catch(Exception e)
        {
            System.out.println(" Exception :"+e.toString());
        }
    }
    
}
