/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mysqlconnectivity;

/**
 *
 * @author Welcome
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Resultsetselect {
    public static void main(String[] args) {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/iks", "root", "");
            Statement st=cn.createStatement();
            
            String sql="SELECT * FROM iks_terms";
            
            ResultSet rs=st.executeQuery(sql);
            
            while(rs.next())
            {
                System.out.println(rs.getInt(1)+"\t"+rs.getString(2));
            }
            cn.close();
        }
        catch(Exception e)
        {
            System.out.println("Exception : "+e.toString());
        }
    }
    
}
