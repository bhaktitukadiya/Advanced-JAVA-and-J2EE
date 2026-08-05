/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mysqlconnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeletePrepared {
    public static void main(String[] args) {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/iks", "root", "");
            Scanner sc=new Scanner(System.in);
            
            System.out.print("Enter Term Id For Delete :");
            int num=sc.nextInt();
            
            String sql="DELETE FROM iks_terms WHERE term_id=?";
            
            PreparedStatement pst=cn.prepareStatement(sql);
            
            pst.setInt(1, num);
            
            int no=pst.executeUpdate();
            
            if(no>0)
            {
                System.out.println("1 Row Deleted");
            }
            else
            {
                System.out.println("Failed......");
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception :"+e.toString());
        }
    }
    
}
