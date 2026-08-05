/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Welcome
 */
public class FindStudent {
    public static void main(String[] args) {
        try
        {
            Connection cn=DBConnection.getConnection();
            
            String sql="SELECT * FROM student WHERE id=?";
            
            PreparedStatement pst=cn.prepareStatement(sql);
            
            pst.setInt(1, 03);
            
            ResultSet rs=pst.executeQuery();
            
            while(rs.next())
            {
                System.out.println(rs.getInt(1)+" "+
                        rs.getString(2)+" "+
                        rs.getString(3)+" "+
                        rs.getFloat(4));
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception :"+e.toString());
        }
    }
    
}
