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
public class InsertRecord {
    public static void main(String[] args) {
        try
        {
            Connection cn = DBConnection.getConnection();
            Statement st=cn.createStatement();
            
            String sql="INSERT INTO student VALUES"
                  +  "(null,'Neha','Porbandar',90),"
                  + "(null,'Smita','Surat',80),"
                  + "(null,'Ashmita','Ahmedabad',95),"
                  + "(null,'Heena','Rajkot',75),"
                  + "(null,'Pooja','Vadodara',85)";
            
            int no=st.executeUpdate(sql);
            
            if(no>0)
            {
                System.out.println("Data Instered");
            }
            else
            {
                System.out.println("Fail......");
            }
            cn.close();
        }
        catch(Exception e)
        {
            System.out.println("Exception : "+e.toString());
        }
    }
    
}
