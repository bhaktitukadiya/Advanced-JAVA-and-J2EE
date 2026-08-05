/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author Welcome
 */
public class AccConnection {
    public static void main(String[] args) {
        try
        {
        String path="D:\\BCA\\Sem-5\\JavaAdvance\\iks.accdb";
        String url="jdbc:ucanaccess://"+path;
        
        Connection cn=DriverManager.getConnection(url);
        
            System.out.println("Connection Successful");
            
            cn.close();
        }
        catch(Exception e)
        {
            System.out.println(" Exception :"+e.toString());
        }
    }
    
}
