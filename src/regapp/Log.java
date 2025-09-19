/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package regapp;

/**
 *
 * @author RC_Student_lab
 */
public class Log {
    
    private String username;
    private String password;
    private String logUser;
    // Constructor


    Log(String logUser, String logPass) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
      
    }

    // Method to check login details
    public boolean authenticate(Registration reg) {
        return this.username.equals(reg.getUsername()) &&
               this.password.equals(reg.getPassword());
    }
}
    

