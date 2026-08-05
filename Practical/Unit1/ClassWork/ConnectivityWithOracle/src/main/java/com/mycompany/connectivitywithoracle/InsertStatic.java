/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.connectivitywithoracle;

/**
 *
 * @author Welcome
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class InsertStatic {
    public static void main(String[] args) {
        try
        {
            Class.forName("oracle.jdbc.OracleDriver");
            
            Connection cn = DriverManager.getConnection(
                "jdbc:oracle:thin:@//localhost:1521/ORCLPDB",
                "system",
                "bhakti233"
            );
            
            Statement st=cn.createStatement();
            
            String sql="INSERT INTO iks VALUES(1,'Shastra') ";
            
            int no=st.executeUpdate(sql);
            
            if(no>0)
            {
                System.out.println("1 Row Inserted");
            }
            else
            {
                System.out.println("Fail");
            }

        }
        catch(Exception e)
        {
                    
        }
    }
    
}
