/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

/**
 *
 * @author Welcome
 */
public class StoredProcedure {
    public static void main(String[] args) {
        try
        {
            Connection cn = DBConnection.getConnection();

            String sql="call ShowStudents()";
            CallableStatement cs=cn.prepareCall(sql);
            
            ResultSet rs=cs.executeQuery();
            
            while(rs.next())
            {
                System.out.println(rs.getInt(1)+" "+rs.getNString(2));
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception : "+e.toString());
        }
    }
            
    
}
