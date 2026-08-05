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

public class UpdateStatic {
    
    public static void main(String[] args) {
        try
        {
            Class.forName("oracle.jdbc.OracleDriver");
            
            Connection cn=DriverManager.getConnection(
                    "jdbc:oracle:thin:@//localhost:1521/ORCLPDB",
                    "system",
                    "bhakti233"
            );
            Statement st=cn.createStatement();
            
            String sql="UPDATE iks SET term_field='MAHABHARAT' WHERE term_id=2";
            
            int no=st.executeUpdate(sql);
            if(no>0)
            {
                System.out.println("1 Row Updated ");
            }
            else
            {
                System.out.println("Fail.....");
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception : "+e.toString());
        }
    }
    
}
