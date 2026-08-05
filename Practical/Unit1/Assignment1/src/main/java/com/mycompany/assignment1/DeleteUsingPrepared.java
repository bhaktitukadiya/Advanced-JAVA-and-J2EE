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
public class DeleteUsingPrepared {
    public static void main(String[] args) {
        try
        {
             Connection cn = DBConnection.getConnection();
             Scanner sc=new Scanner(System.in);
             
             System.out.print("Enter Student Id To Delete Student");
             int id=sc.nextInt();
             
             String sql="DELETE FROM student WHERE id=?";
             
             PreparedStatement pst=cn.prepareStatement(sql);
             
             pst.setInt(1, id);
             
             int no=pst.executeUpdate();
             if(no>0)
             {
                 System.out.println("Record Delete ");
             }
             else
             {
                 System.out.println("Fail...");
             }
             pst.close();
             cn.close();
        }
        catch(Exception e)
        {
            System.out.println("Exception : "+e.toString());
        }
    }
    
}
