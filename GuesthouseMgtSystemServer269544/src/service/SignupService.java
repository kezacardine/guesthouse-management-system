package service;

import model.Signup;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.UserSession;

/**
 * Service interface for Signup/Authentication operations
 * Defines business logic methods for user authentication and management
 * Extends Remote for RMI functionality
 */
public interface SignupService extends Remote {
    
    /**
     * Registers a new user
     * @param user The signup object containing user details
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean registerUser(Signup user) throws RemoteException;
    
    /**
     * Authenticates a user based on email and password
     * @param email The user's email
     * @param password The user's password
     * @return Signup object if authentication succeeds, null otherwise
     * @throws RemoteException if RMI communication fails
     */
    Signup authenticateUser(String email, String password) throws RemoteException;
    
    /**
     * Updates user information
     * @param user The signup object with updated information
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean updateUser(Signup user) throws RemoteException;
    
    /**
     * Deletes a user account
     * @param email The email of the user to delete
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean deleteUser(String email) throws RemoteException;
    
    /**
     * Retrieves a user by email
     * @param email The email of the user to retrieve
     * @return Signup object if found, null otherwise
     * @throws RemoteException if RMI communication fails
     */
    Signup getUserByEmail(String email) throws RemoteException;
    
    /**
     * Retrieves all users
     * @return List of all users
     * @throws RemoteException if RMI communication fails
     */
    List<Signup> getAllUsers() throws RemoteException;
    
    /**
     * Checks if an email already exists
     * @param email The email to check
     * @return true if email exists, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean isEmailExists(String email) throws RemoteException;
    
    /**
     * Updates user password
     * @param email The user's email
     * @param oldPassword The current password
     * @param newPassword The new password
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean changePassword(String email, String oldPassword, String newPassword) throws RemoteException;
    
    /**
     * Validates user data before creating/updating
     * @param user The user to validate
     * @return true if valid, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean validateUser(Signup user) throws RemoteException;
    
    /**
     * Validates email format
     * @param email The email to validate
     * @return true if valid, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean validateEmail(String email) throws RemoteException;
    
    /**
     * Validates password strength
     * @param password The password to validate
     * @return true if valid, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean validatePassword(String password) throws RemoteException;
    
    /**
     * Gets total number of registered users
     * @return Total number of users
     * @throws RemoteException if RMI communication fails
     */
    int getTotalUsersCount() throws RemoteException;
    
   // Add these methods to your existing SignupService interface
boolean initiateOTPRegistration(Signup user) throws RemoteException;
boolean completeOTPRegistration(Signup user, String otp) throws RemoteException;
boolean initiateOTPLogin(String email, String password) throws RemoteException;
Signup completeOTPLogin(String email, String otp) throws RemoteException;
boolean resendOTP(String email, String purpose) throws RemoteException;

// NEW: Session Management Methods (add these)
    String createUserSession(Signup user, String loginMethod) throws RemoteException;
    boolean validateSession(String sessionId) throws RemoteException;
    void destroySession(String sessionId) throws RemoteException;
    void updateSessionActivity(String sessionId) throws RemoteException;
    void setSessionAttribute(String sessionId, String key, Object value) throws RemoteException;
    Object getSessionAttribute(String sessionId, String key) throws RemoteException;
    UserSession getSession(String sessionId) throws RemoteException;
    boolean isUserLoggedIn(String userEmail) throws RemoteException;
    void logoutAllUserSessions(String userEmail) throws RemoteException;
    int getActiveSessionCount() throws RemoteException;
    
    // NEW: Session-aware business methods
    String getWelcomeMessage(String sessionId) throws RemoteException;
    String getUserProfile(String sessionId) throws RemoteException;
    boolean updateUserProfile(String sessionId, String profileData) throws RemoteException;
    String[] getUserBookings(String sessionId) throws RemoteException;
    String[] getAvailableRooms(String sessionId, String checkIn, String checkOut) throws RemoteException;
    
}