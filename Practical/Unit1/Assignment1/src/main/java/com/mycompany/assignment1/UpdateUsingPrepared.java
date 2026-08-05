/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

/**
 *
 * @author Welcome
 */
public class UpdateUsingPrepared {
    public static void main(String[] args) {
        try
        {
            Connection cn = DBConnection.getConnection();
            
            Scanner sc=new Scanner(System.in);
            
            System.out.print("Enter Id to update Student :");
            int id=sc.nextInt();
            
            System.out.print("Enter Name To Update :");
            String nm=sc.next();
            
            System.out.print("ENter City :");
            String ct=sc.next();
            
            System.out.print("Enter Marks :");
            float mrk=sc.nextFloat();
            
            String sql="UPDATE student SET name=?,city=?,marks=? WHERE id=?";
            
            PreparedStatement pst=cn.prepareStatement(sql);
            
            pst.setString(1, nm);
            pst.setString(2, ct);
            pst.setFloat(3, mrk);
            pst.setInt(4, id);
            
            int no=pst.executeUpdate();
            
            if(no>0)
            {
                System.out.println("Record Updated");
            }
            else
            {
                System.out.println("No Record Found With ID ="+id);
            }
            cn.close();
        }
        catch(Exception e)
        {
            System.out.println("Exception :"+e.toString());
        }
    }
    
}
