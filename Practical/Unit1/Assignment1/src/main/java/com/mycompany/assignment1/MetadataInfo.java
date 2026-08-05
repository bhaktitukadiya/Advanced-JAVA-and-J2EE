/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

/**
 *
 * @author Welcome
 */
public class MetadataInfo {
    public static void main(String[] args) {
        try
        {
            Connection cn=DBConnection.getConnection();
            
            Statement st=cn.createStatement();
            String sql="SELECT * FROM student";
            ResultSet rs=st.executeQuery(sql);
            ResultSetMetaData md=rs.getMetaData();
            
            System.out.println("Columns :"+ md.getColumnCount());
            
            for(int i=1; i<=md.getColumnCount(); i++)
            {
                System.out.println(md.getColumnName(i));
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception :"+e.toString());
        }
    }
    
}
