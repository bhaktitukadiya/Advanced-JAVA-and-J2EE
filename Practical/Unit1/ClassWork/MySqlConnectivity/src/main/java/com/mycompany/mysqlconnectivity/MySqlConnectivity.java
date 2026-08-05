/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mysqlconnectivity;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Welcome
 */
public class MySqlConnectivity {

    public static void main(String[] args) {

      try
      {
          Class.forName("com.mysql.cj.jdbc.Driver");
          
          Connection cn=DriverManager.getConnection("jdbc:MySql://localhost:3306/iks", "root", "");
          
          Statement st=cn.createStatement();
          
          if(cn!=null)
          {
              System.out.println("Connection Successful");
          }
          else
          {
              System.out.println("Connection Fail");
          }
          
          String sql="INSERT INTO iks_terms VALUES (null,'Veda')";
          
          int no=st.executeUpdate(sql);
          
          if(no>0)
          {
              System.out.println("1 Row Inserted");
          }
          else
          {
              System.out.println("Error");
          }
      
      }
      catch(Exception e)
      {
          System.out.println("Exception :"+e.toString());
      }
    }
}
