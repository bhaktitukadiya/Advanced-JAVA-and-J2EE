/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentProject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        int choice;

        do {

            System.out.println("\n============= Student Management System =============");
            System.out.println("                1. Insert Student");
            System.out.println("                2.Update Student");
            System.out.println("                3. Delete Student (Soft Delete)");
            System.out.println("                4. Search Student");
            System.out.println("                5. Display All Students");
            System.out.println("                6. Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch(choice){

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name=sc.nextLine();

                    System.out.print("Enter Course : ");
                    String course=sc.nextLine();

                    System.out.print("Enter Marks : ");
                    double marks=sc.nextDouble();

                    Student s=new Student(name,course,marks);

                    dao.insertStudent(s);

                    break;

                case 2:

                    System.out.print("Enter ID : ");
                    int id=sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name : ");
                    name=sc.nextLine();

                    System.out.print("Enter New Course : ");
                    course=sc.nextLine();

                    System.out.print("Enter New Marks : ");
                    marks=sc.nextDouble();

                    Student st=new Student(id,name,course,marks);

                    dao.updateStudent(st);

                    break;

                case 3:

                    System.out.print("Enter ID : ");
                    id=sc.nextInt();

                    dao.deleteStudent(id);

                    break;

                case 4:

                    System.out.print("Enter ID : ");
                    id=sc.nextInt();

                    dao.searchStudent(id);

                    break;

                case 5:

                    dao.displayStudents();

                    break;

                case 6:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice");

            }

        } while(choice!=6);

        sc.close();

    }

}