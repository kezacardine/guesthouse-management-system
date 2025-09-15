/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
/**
 *
 * @author Hp
 */
public interface EmailOTPService extends Remote {
 /**
     * Generates and sends OTP to user's email
     * @param email The user's email address
     * @param purpose The purpose of OTP (LOGIN, REGISTRATION, PASSWORD_RESET)
     * @return true if OTP sent successfully, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean sendOTP(String email, String purpose) throws RemoteException;
    
    /**
     * Verifies the OTP entered by user
     * @param email The user's email address
     * @param otp The OTP entered by user
     * @param purpose The purpose of OTP verification
     * @return true if OTP is valid, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean verifyOTP(String email, String otp, String purpose) throws RemoteException;
    
    /**
     * Resends OTP to user's email
     * @param email The user's email address
     * @param purpose The purpose of OTP
     * @return true if OTP resent successfully, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean resendOTP(String email, String purpose) throws RemoteException;
    
    /**
     * Invalidates/clears OTP for a user
     * @param email The user's email address
     * @param purpose The purpose of OTP
     * @return true if OTP cleared successfully, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean clearOTP(String email, String purpose) throws RemoteException;
    
    /**
     * Checks if OTP is expired
     * @param email The user's email address
     * @param purpose The purpose of OTP
     * @return true if OTP is expired, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean isOTPExpired(String email, String purpose) throws RemoteException;
    
    /**
     * Gets remaining attempts for OTP verification
     * @param email The user's email address
     * @param purpose The purpose of OTP
     * @return Number of remaining attempts
     * @throws RemoteException if RMI communication fails
     */
    int getRemainingAttempts(String email, String purpose) throws RemoteException;
    
}
