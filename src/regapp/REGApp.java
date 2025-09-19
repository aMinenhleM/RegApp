/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package regapp;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class REGApp {

    private static Object input;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        

    Scanner input = new Scanner(System.in);

    // === Registration ===
    System.out.println("=== Registration ===");
    System.out.print("Enter username: ");
    String regUser = input.nextLine();
    System.out.print("Enter password: ");
    String regPass = input.nextLine();
    System.out.print("Enter cell number: ");
    String regCell = input.nextLine();
    System.out.print("Enter first name: ");
    String regFirst = input.nextLine();
    System.out.print("Enter last name: ");
    String regLast = input.nextLine();


    Registration reg = new Registration(regUser, regPass);
    System.out.println("Registration successful!\n");

    // === Login ===
    System.out.println("=== Login ===");
    System.out.print("Enter username: ");
    String loginUser = input.nextLine();
    System.out.print("Enter password: ");
    String loginPass = input.nextLine();
    
    // Add your login validation logic here
    // For example:
    if (loginUser.equals(regUser) && loginPass.equals(regPass)) {
        System.out.println("Login successful!");
    } else {
        System.out.println("Invalid credentials!");
    }
}
}



    

        
    
        

    