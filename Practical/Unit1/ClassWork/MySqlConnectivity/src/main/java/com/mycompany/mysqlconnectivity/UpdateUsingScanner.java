
package com.mycompany.mysqlconnectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author Welcome
 */
public class UpdateUsingScanner {
    
    public static void main(String[] args) {
        
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection cn=DriverManager.getConnection("jdbc:MySql://localhost:3306/iks", "root", "");
            Statement st=cn.createStatement();
            
            Scanner sc=new Scanner(System.in);
            System.out.println(" Enter Term Name For Iks : ");
            String Name=sc.next();
            
            System.out.println(" Enter Id : ");
            int Id=sc.nextInt();
            
            String sql="UPDATE iks_terms SET term_field='"+Name+"' Where termid='"+Id+"'";
            
            int no=st.executeUpdate(sql);
            
            if(no>0)
            {
                System.out.println(" 1 Row Update ");
            }
            else
            {
                System.out.println(" Error");
            }
        }
        catch(Exception e)
        {
            System.out.println("Exception : "+e.toString());
        }
    }
}
