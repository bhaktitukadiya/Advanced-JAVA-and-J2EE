/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

import java.sql.Connection;

/**
 *
 * @author Welcome
 */
public class CollegeConnection {
    public static void main(String[] args) {
        try
        {
           Connection cn = DBConnection.getConnection();
            
            if(cn != null)
            {
                System.out.println("Connection Seccessfuly");
            }
            else
            {
                System.out.println("Fail........");
            }
        }
        catch(Exception e)
        {
            System.out.println(" Exception : "+e.toString());
        }
    }
    
}
