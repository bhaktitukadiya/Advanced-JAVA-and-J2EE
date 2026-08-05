/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentProject;

import java.sql.*;
import java.util.*;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    // Insert Student

    public void insertStudent(Student s) {

        try {

            String sql = "INSERT INTO students(name,course,marks) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setString(2, s.getCourse());
            ps.setDouble(3, s.getMarks());

            int i = ps.executeUpdate();

            if(i>0)
                System.out.println("Student Inserted Successfully");

        } catch(Exception e){
            e.printStackTrace();
        }

    }

    // Update Student

    public void updateStudent(Student s){

        try{

            String sql="UPDATE students SET name=?,course=?,marks=? WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setString(1,s.getName());
            ps.setString(2,s.getCourse());
            ps.setDouble(3,s.getMarks());
            ps.setInt(4,s.getId());

            int i=ps.executeUpdate();

            if(i>0)
                System.out.println("Student Updated Successfully");

            else
                System.out.println("Student Not Found");

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    // Soft Delete

    public void deleteStudent(int id){

        try{

            String sql="UPDATE students SET status='DELETED' WHERE id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,id);

            int i=ps.executeUpdate();

            if(i>0)
                System.out.println("Student Deleted Successfully");

            else
                System.out.println("Student Not Found");

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    // Search Student

    public void searchStudent(int id){

        try{

            String sql="SELECT * FROM students WHERE id=? AND status='ACTIVE'";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                System.out.println("--------------------------");
                System.out.println("ID : "+rs.getInt("id"));
                System.out.println("Name : "+rs.getString("name"));
                System.out.println("Course : "+rs.getString("course"));
                System.out.println("Marks : "+rs.getDouble("marks"));
                System.out.println("--------------------------");

            }else{

                System.out.println("Student Not Found");

            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    // Display All Students

    public void displayStudents(){

        try{

            String sql="SELECT * FROM students WHERE status='ACTIVE'";

            PreparedStatement ps=con.prepareStatement(sql);

            ResultSet rs=ps.executeQuery();

            System.out.println("\nID\tName\tCourse\tMarks");

            while(rs.next()){

                System.out.println(
                        rs.getInt("id")+"\t"+
                        rs.getString("name")+"\t"+
                        rs.getString("course")+"\t"+
                        rs.getDouble("marks")
                );

            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }

}