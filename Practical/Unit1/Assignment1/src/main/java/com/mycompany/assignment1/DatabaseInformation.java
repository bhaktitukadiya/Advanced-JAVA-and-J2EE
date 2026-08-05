/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

import java.sql.Connection;
import java.sql.DatabaseMetaData;

/**
 *
 * @author Welcome
 */
public class DatabaseInformation {
    public static void main(String[] args) {
        try
        {
            Connection cn=DBConnection.getConnection();
            
            DatabaseMetaData dm=cn.getMetaData();
            
            System.out.println("DataBase Name : "+dm.getDatabaseProductName());
            System.out.println(" DataBase  Driver Name:"+dm.getDriverName());
            System.out.println(" Database UserName :"+dm.getUserName());
        }
        catch(Exception e)
        {
            System.out.println("Exception :"+e.toString());
        }
    }
    
}
