/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author Welcome
 */
public class CreateTable {
    public static void main(String[] args) {
        try
        {
            Connection cn = DBConnection.getConnection();
            Statement st=cn.createStatement();
            
            String sql="CREATE TABLE student("
                    + "id INT AUTO_INCREMENT PRIMARY KEY,"
                    + "name VARCHAR (30),"
                    + "city VARCHAR (30),"
                    + "marks float(5,2)"
                    +")";
            
            int no=st.executeUpdate(sql);
            if(no>0)
            {
                System.out.println("Table Already Exist ");
            }
            else
            {
                System.out.println("Fail.....");
            }
        }
        catch(Exception e)
        {
            System.out.println("Exceptio :"+e.toString());
        }
    }
    
}
