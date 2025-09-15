/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util;

import java.util.Random;
import javax.swing.JOptionPane;
/**
 *
 * @author Hp
 */
public class EmailService {
    
     
    /**
     * Generates a random 6-digit OTP
     */
    public static String generateOTP() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }
    
    /**
     * Simulates sending OTP email by printing to console
     */
    public static boolean sendOTPEmail(String toEmail, String otp, String purpose, String userName) {
        try {
            System.out.println("==================================================");
            System.out.println("VOY GUEST HOUSE - OTP EMAIL SIMULATION");
            System.out.println("==================================================");
            System.out.println("To: " + toEmail);
            System.out.println("Purpose: " + purpose);
            System.out.println("User: " + (userName != null ? userName : "Guest"));
            System.out.println("");
            System.out.println("YOUR OTP CODE: " + otp);
            System.out.println("");
            System.out.println("Copy this code and enter it in the verification dialog.");
            System.out.println("Code expires in 5 minutes.");
            System.out.println("==================================================");
            
            return true;
        } catch (Exception e) {
            System.err.println("Error displaying OTP: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Validates email format
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return email.contains("@") && email.contains(".");
    }
    
    /**
     * Sends a test email
     */
    public static boolean sendTestEmail(String testEmail) {
        return sendOTPEmail(testEmail, "123456", "TEST", "Test User");
    }
}
