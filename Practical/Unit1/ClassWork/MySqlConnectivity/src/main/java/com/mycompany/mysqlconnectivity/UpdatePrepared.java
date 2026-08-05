/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mysqlconnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class UpdatePrepared {
    public static void main(String[] args) {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/iks", "root", "");
            Scanner sc=new Scanner(System.in);
            
            String sql="UPDATE iks SET term_field=";
        }
        catch(Exception e)
        {
            System.out.println(" ExcepTion : "+e.toString());
        }
    }
    
}
