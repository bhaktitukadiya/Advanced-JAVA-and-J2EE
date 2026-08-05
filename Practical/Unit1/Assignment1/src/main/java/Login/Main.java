/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Login;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LoginDAO dao = new LoginDAO();

        System.out.println("===== Login Validation System =====");

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        boolean result = dao.validateLogin(username, password);

        if (result) {
            System.out.println("\nLogin Successful!");
            System.out.println("Welcome " + username);
        } else {
            System.out.println("\nInvalid Username or Password!");
        }

        sc.close();
    }
}