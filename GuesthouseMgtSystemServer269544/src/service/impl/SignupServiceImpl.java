package service.impl;

import service.SignupService;
import dao.SignupDao;
import model.Signup;
import model.UserSession; // You need to create this
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;
import java.util.UUID;
import java.util.regex.Pattern;
import util.EmailService;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Enhanced Implementation of SignupService interface with Session Management
 * Contains business logic for user authentication, management, and session handling
 * Extends UnicastRemoteObject for RMI support
 */
public class SignupServiceImpl extends UnicastRemoteObject implements SignupService {
    
    // Existing fields
    private SignupDao signupDao;
    private static final String EMAIL_PATTERN = 
        "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);
    
    // OTP management
    private static final ConcurrentMap<String, String> pendingOTPs = new ConcurrentHashMap<>();
    private static final ConcurrentMap<String, Signup> pendingRegistrations = new ConcurrentHashMap<>();
    
    // NEW: Session management fields
    private ConcurrentHashMap<String, UserSession> activeSessions;
    private ConcurrentHashMap<String, List<String>> userSessionMap;
    private ScheduledExecutorService sessionCleanupService;
    private final long SESSION_TIMEOUT_MINUTES = 30;
    
    public SignupServiceImpl() throws RemoteException {
        super();
        this.signupDao = new SignupDao();
        
        // Initialize session management
        this.activeSessions = new ConcurrentHashMap<>();
        this.userSessionMap = new ConcurrentHashMap<>();
        this.sessionCleanupService = Executors.newSingleThreadScheduledExecutor();
        
        // Start session cleanup every 5 minutes
        sessionCleanupService.scheduleAtFixedRate(this::cleanupExpiredSessions, 
                                                 5, 5, TimeUnit.MINUTES);
        
        System.out.println("✅ SignupService with Session Management initialized");
    }
    
    // ========================================
    // EXISTING USER MANAGEMENT METHODS - KEEP ALL AS IS
    // ========================================
    
    @Override
    public boolean registerUser(Signup user) throws RemoteException {
        try {
            if (!validateUser(user)) {
                return false;
            }
            
            if (signupDao.checkEmailExists(user.getEmail())) {
                System.out.println("Email already exists");
                return false;
            }
            
            int result = signupDao.registerUser(user);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public Signup authenticateUser(String email, String password) throws RemoteException {
        try {
            if (email == null || email.trim().isEmpty()) {
                System.out.println("Email cannot be empty");
                return null;
            }
            
            if (password == null || password.trim().isEmpty()) {
                System.out.println("Password cannot be empty");
                return null;
            }
            
            return signupDao.authenticateUser(email.trim(), password);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean updateUser(Signup user) throws RemoteException {
        try {
            if (!validateUser(user)) {
                return false;
            }
            
            if (!signupDao.checkEmailExists(user.getEmail())) {
                System.out.println("User does not exist");
                return false;
            }
            
            int result = signupDao.updateUser(user);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean deleteUser(String email) throws RemoteException {
        try {
            if (email == null || email.trim().isEmpty()) {
                System.out.println("Email cannot be empty");
                return false;
            }
            
            if (!signupDao.checkEmailExists(email.trim())) {
                System.out.println("User does not exist");
                return false;
            }
            
            int result = signupDao.deleteUser(email.trim());
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public Signup getUserByEmail(String email) throws RemoteException {
        try {
            if (email == null || email.trim().isEmpty()) {
                System.out.println("Email cannot be empty");
                return null;
            }
            
            return signupDao.getUserByEmail(email.trim());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Signup> getAllUsers() throws RemoteException {
        try {
            return signupDao.getAllUsers();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean isEmailExists(String email) throws RemoteException {
        try {
            if (email == null || email.trim().isEmpty()) {
                return false;
            }
            
            return signupDao.checkEmailExists(email.trim());
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean changePassword(String email, String oldPassword, String newPassword) throws RemoteException {
        try {
            if (email == null || email.trim().isEmpty()) {
                System.out.println("Email cannot be empty");
                return false;
            }
            
            if (oldPassword == null || oldPassword.trim().isEmpty()) {
                System.out.println("Old password cannot be empty");
                return false;
            }
            
            if (!validatePassword(newPassword)) {
                return false;
            }
            
            Signup user = signupDao.authenticateUser(email.trim(), oldPassword);
            if (user == null) {
                System.out.println("Invalid old password");
                return false;
            }
            
            int result = signupDao.updatePassword(email.trim(), newPassword);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean validateUser(Signup user) throws RemoteException {
        if (user == null) {
            System.out.println("User cannot be null");
            return false;
        }
        
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            System.out.println("Name cannot be empty");
            return false;
        }
        
        if (user.getName().trim().length() < 2) {
            System.out.println("Name must be at least 2 characters long");
            return false;
        }
        
        if (!validateEmail(user.getEmail())) {
            return false;
        }
        
        if (!validatePassword(user.getPassword())) {
            return false;
        }
        
        return true;
    }
    
    @Override
    public boolean validateEmail(String email) throws RemoteException {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Email cannot be empty");
            return false;
        }
        
        if (!pattern.matcher(email.trim()).matches()) {
            System.out.println("Invalid email format");
            return false;
        }
        
        return true;
    }
    
    @Override
    public boolean validatePassword(String password) throws RemoteException {
        if (password == null || password.trim().isEmpty()) {
            System.out.println("Password cannot be empty");
            return false;
        }
        
        if (password.length() < 6) {
            System.out.println("Password must be at least 6 characters long");
            return false;
        }
        
        if (password.length() > 50) {
            System.out.println("Password cannot be more than 50 characters long");
            return false;
        }
        
        boolean hasLetter = false;
        boolean hasDigit = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isLetter(c)) {
                hasLetter = true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }
        
        if (!hasLetter) {
            System.out.println("Password must contain at least one letter");
            return false;
        }
        
        if (!hasDigit) {
            System.out.println("Password must contain at least one number");
            return false;
        }
        
        return true;
    }
    
    @Override
    public int getTotalUsersCount() throws RemoteException {
        try {
            List<Signup> users = signupDao.getAllUsers();
            return users != null ? users.size() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    // ========================================
    // OTP METHODS - KEEP ALL AS IS
    // ========================================
    
    @Override
    public boolean initiateOTPRegistration(Signup user) throws RemoteException {
        try {
            if (!validateUser(user)) {
                System.out.println("User validation failed for OTP registration");
                return false;
            }
            
            if (signupDao.checkEmailExists(user.getEmail())) {
                System.out.println("Email already exists for OTP registration");
                return false;
            }
            
            String otp = EmailService.generateOTP();
            String email = user.getEmail().trim().toLowerCase();
            pendingRegistrations.put(email, user);
            pendingOTPs.put(email + "_REGISTRATION", otp);
            
            boolean otpSent = EmailService.sendOTPEmail(email, otp, "REGISTRATION", user.getName());
            
            if (otpSent) {
                System.out.println("OTP registration initiated for: " + email);
                return true;
            } else {
                pendingRegistrations.remove(email);
                pendingOTPs.remove(email + "_REGISTRATION");
                return false;
            }
            
        } catch (Exception e) {
            System.err.println("Error initiating OTP registration: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean completeOTPRegistration(Signup user, String otp) throws RemoteException {
        try {
            String email = user.getEmail().trim().toLowerCase();
            String storedOTP = pendingOTPs.get(email + "_REGISTRATION");
            Signup pendingUser = pendingRegistrations.get(email);
            
            if (storedOTP == null || pendingUser == null) {
                System.out.println("No pending registration found for: " + email);
                return false;
            }
            
            if (!storedOTP.equals(otp)) {
                System.out.println("Invalid OTP for registration: " + email);
                return false;
            }
            
            int result = signupDao.registerUser(pendingUser);
            
            if (result > 0) {
                pendingRegistrations.remove(email);
                pendingOTPs.remove(email + "_REGISTRATION");
                System.out.println("OTP registration completed successfully for: " + email);
                return true;
            } else {
                System.out.println("Failed to register user after OTP verification: " + email);
                return false;
            }
            
        } catch (Exception e) {
            System.err.println("Error completing OTP registration: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean initiateOTPLogin(String email, String password) throws RemoteException {
        try {
            Signup user = authenticateUser(email, password);
            if (user == null) {
                System.out.println("Invalid credentials for OTP login");
                return false;
            }
            
            String otp = EmailService.generateOTP();
            pendingOTPs.put(email.trim().toLowerCase() + "_LOGIN", otp);
            
            boolean otpSent = EmailService.sendOTPEmail(email, otp, "LOGIN", user.getName());
            
            if (otpSent) {
                System.out.println("OTP login initiated for: " + email);
                return true;
            }
            
            return false;
            
        } catch (Exception e) {
            System.err.println("Error initiating OTP login: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public Signup completeOTPLogin(String email, String otp) throws RemoteException {
        try {
            String storedOTP = pendingOTPs.get(email.trim().toLowerCase() + "_LOGIN");
            
            if (storedOTP == null) {
                System.out.println("No pending login found for: " + email);
                return null;
            }
            
            if (!storedOTP.equals(otp)) {
                System.out.println("Invalid OTP for login: " + email);
                return null;
            }
            
            Signup user = signupDao.getUserByEmail(email.trim());
            
            if (user != null) {
                pendingOTPs.remove(email.trim().toLowerCase() + "_LOGIN");
                System.out.println("OTP login completed successfully for: " + email);
            }
            
            return user;
            
        } catch (Exception e) {
            System.err.println("Error completing OTP login: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean resendOTP(String email, String purpose) throws RemoteException {
        try {
            String key = email.trim().toLowerCase() + "_" + purpose.toUpperCase();
            
            String otp = EmailService.generateOTP();
            pendingOTPs.put(key, otp);
            
            String userName = null;
            if (signupDao.checkEmailExists(email)) {
                Signup user = signupDao.getUserByEmail(email);
                if (user != null) {
                    userName = user.getName();
                }
            }
            
            return EmailService.sendOTPEmail(email, otp, purpose, userName);
            
        } catch (Exception e) {
            System.err.println("Error resending OTP: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    // ========================================
    // NEW: SESSION MANAGEMENT METHODS
    // ========================================
    
    @Override
    public String createUserSession(Signup user, String loginMethod) throws RemoteException {
        try {
            String sessionId = UUID.randomUUID().toString();
            UserSession session = new UserSession(sessionId, user, loginMethod);
            
            // Store session
            activeSessions.put(sessionId, session);
            
            // Track user sessions
            userSessionMap.computeIfAbsent(user.getEmail().toLowerCase(), k -> new ArrayList<>()).add(sessionId);
            
            // Store initial session data
            session.setAttribute("loginTimestamp", new Date());
            session.setAttribute("userRole", "guest");
            session.setAttribute("loginLocation", "VOY Guest House System");
            
            System.out.println("🔐 Session created: " + sessionId.substring(0, 8) + "... for user: " + user.getEmail() + 
                             " via " + loginMethod + " login");
            
            return sessionId;
            
        } catch (Exception e) {
            System.err.println("❌ Error creating session: " + e.getMessage());
            throw new RemoteException("Failed to create session", e);
        }
    }
    
    @Override
    public boolean validateSession(String sessionId) throws RemoteException {
        try {
            UserSession session = activeSessions.get(sessionId);
            if (session != null && session.isActive()) {
                if (!session.isExpired(SESSION_TIMEOUT_MINUTES)) {
                    session.updateLastAccessTime();
                    return true;
                } else {
                    // Session expired
                    destroySession(sessionId);
                }
            }
            return false;
        } catch (Exception e) {
            System.err.println("❌ Error validating session: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public void destroySession(String sessionId) throws RemoteException {
        try {
            UserSession session = activeSessions.remove(sessionId);
            if (session != null) {
                session.setActive(false);
                
                // Remove from user session map
                List<String> userSessions = userSessionMap.get(session.getUserEmail().toLowerCase());
                if (userSessions != null) {
                    userSessions.remove(sessionId);
                    if (userSessions.isEmpty()) {
                        userSessionMap.remove(session.getUserEmail().toLowerCase());
                    }
                }
                
                System.out.println("🗑️ Session destroyed: " + sessionId.substring(0, 8) + "... for user: " + session.getUserEmail());
            }
        } catch (Exception e) {
            System.err.println("❌ Error destroying session: " + e.getMessage());
            throw new RemoteException("Failed to destroy session", e);
        }
    }
    
    @Override
    public void updateSessionActivity(String sessionId) throws RemoteException {
        try {
            UserSession session = activeSessions.get(sessionId);
            if (session != null && session.isActive()) {
                session.updateLastAccessTime();
            }
        } catch (Exception e) {
            // Silent fail for activity updates
        }
    }
    
    @Override
    public void setSessionAttribute(String sessionId, String key, Object value) throws RemoteException {
        try {
            if (validateSession(sessionId)) {
                UserSession session = activeSessions.get(sessionId);
                session.setAttribute(key, value);
            } else {
                throw new RemoteException("Session invalid or expired. Please login again.");
            }
        } catch (Exception e) {
            throw new RemoteException("Failed to set session attribute: " + e.getMessage(), e);
        }
    }
    
    @Override
    public Object getSessionAttribute(String sessionId, String key) throws RemoteException {
        try {
            if (validateSession(sessionId)) {
                UserSession session = activeSessions.get(sessionId);
                return session.getAttribute(key);
            } else {
                throw new RemoteException("Session invalid or expired. Please login again.");
            }
        } catch (Exception e) {
            throw new RemoteException("Failed to get session attribute: " + e.getMessage(), e);
        }
    }
    
    @Override
    public UserSession getSession(String sessionId) throws RemoteException {
        try {
            if (validateSession(sessionId)) {
                return activeSessions.get(sessionId);
            }
            return null;
        } catch (Exception e) {
            throw new RemoteException("Failed to get session: " + e.getMessage(), e);
        }
    }
    
    @Override
    public boolean isUserLoggedIn(String userEmail) throws RemoteException {
        try {
            List<String> userSessions = userSessionMap.get(userEmail.toLowerCase());
            if (userSessions != null) {
                for (String sessionId : userSessions) {
                    if (validateSession(sessionId)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public void logoutAllUserSessions(String userEmail) throws RemoteException {
        try {
            List<String> userSessions = userSessionMap.get(userEmail.toLowerCase());
            if (userSessions != null) {
                List<String> sessionsCopy = new ArrayList<>(userSessions);
                for (String sessionId : sessionsCopy) {
                    destroySession(sessionId);
                }
            }
            System.out.println("🚪 All sessions logged out for user: " + userEmail);
        } catch (Exception e) {
            throw new RemoteException("Failed to logout all sessions: " + e.getMessage(), e);
        }
    }
    
    @Override
    public int getActiveSessionCount() throws RemoteException {
        return activeSessions.size();
    }
    
    @Override
    public String getWelcomeMessage(String sessionId) throws RemoteException {
        if (!validateSession(sessionId)) {
            throw new RemoteException("Session invalid or expired. Please login again.");
        }
        
        updateSessionActivity(sessionId);
        UserSession session = getSession(sessionId);
        
        return "🎉 Welcome back, " + session.getUserName() + "!\n\n" +
               "✅ Logged in via " + session.getLoginMethod().toUpperCase() + " authentication\n" +
               "🕒 Session started: " + session.getCreationTime() + "\n" +
               "🏨 VOY Guest House Management System";
    }
    
    @Override
    public String getUserProfile(String sessionId) throws RemoteException {
        if (!validateSession(sessionId)) {
            throw new RemoteException("Session invalid or expired. Please login again.");
        }
        
        updateSessionActivity(sessionId);
        UserSession session = getSession(sessionId);
        
        return "👤 User Profile\n" +
               "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n" +
               "Name: " + session.getUserName() + "\n" +
               "Email: " + session.getUserEmail() + "\n" +
               "User ID: " + session.getUserId() + "\n" +
               "Login Method: " + session.getLoginMethod().toUpperCase() + "\n" +
               "Session Created: " + session.getCreationTime() + "\n" +
               "Last Activity: " + session.getLastAccessTime() + "\n" +
               "Session ID: " + session.getSessionId().substring(0, 8) + "...";
    }
    
    @Override
    public boolean updateUserProfile(String sessionId, String profileData) throws RemoteException {
        if (!validateSession(sessionId)) {
            throw new RemoteException("Session invalid or expired. Please login again.");
        }
        
        updateSessionActivity(sessionId);
        
        // Store profile update in session temporarily
        setSessionAttribute(sessionId, "pendingProfileUpdate", profileData);
        setSessionAttribute(sessionId, "profileUpdateTimestamp", new Date());
        
        System.out.println("📝 Profile update stored in session for user: " + getSession(sessionId).getUserEmail());
        return true;
    }
    
    @Override
    public String[] getUserBookings(String sessionId) throws RemoteException {
        if (!validateSession(sessionId)) {
            throw new RemoteException("Session invalid or expired. Please login again.");
        }
        
        updateSessionActivity(sessionId);
        UserSession session = getSession(sessionId);
        
        // Simulate getting bookings - in real app, you'd call BookingService
        return new String[] {
            "🏨 Room 101 - Deluxe Suite - " + session.getUserName() + " - Dec 25-27, 2024",
            "🏨 Room 205 - Standard Room - " + session.getUserName() + " - Jan 10-12, 2025",
            "🏨 Room 301 - Family Suite - " + session.getUserName() + " - Feb 14-16, 2025"
        };
    }
    
    @Override
    public String[] getAvailableRooms(String sessionId, String checkIn, String checkOut) throws RemoteException {
        if (!validateSession(sessionId)) {
            throw new RemoteException("Session invalid or expired. Please login again.");
        }
        
        updateSessionActivity(sessionId);
        
        // Store search criteria in session
        setSessionAttribute(sessionId, "lastRoomSearch", checkIn + " to " + checkOut);
        setSessionAttribute(sessionId, "searchTimestamp", new Date());
        
        // Simulate room availability - in real app, you'd call RoomService
        return new String[] {
            "🏨 Deluxe Suite - $150/night - Ocean View - Available",
            "🏨 Standard Room - $100/night - Garden View - Available", 
            "🏨 Family Suite - $250/night - Beach Front - Available",
            "🏨 Premium Room - $200/night - City View - Available"
        };
    }
    
    // ========================================
    // CLEANUP AND UTILITY METHODS
    // ========================================
    
    private void cleanupExpiredSessions() {
        try {
            List<String> expiredSessions = new ArrayList<>();
            
            for (UserSession session : activeSessions.values()) {
                if (session.isExpired(SESSION_TIMEOUT_MINUTES)) {
                    expiredSessions.add(session.getSessionId());
                }
            }
            
            for (String sessionId : expiredSessions) {
                try {
                    destroySession(sessionId);
                } catch (Exception e) {
                    System.err.println("Error destroying expired session: " + e.getMessage());
                }
            }
            
            if (!expiredSessions.isEmpty()) {
                System.out.println("🧹 Cleaned up " + expiredSessions.size() + " expired sessions");
            }
        } catch (Exception e) {
            System.err.println("❌ Error during session cleanup: " + e.getMessage());
        }
    }
    
    // Enhanced cleanup method
    public void cleanup() {
        try {
            if (sessionCleanupService != null) {
                sessionCleanupService.shutdown();
                System.out.println("🛑 Session cleanup service stopped");
            }
            
            if (signupDao != null) {
                signupDao.closeSessionFactory();
                System.out.println("🛑 DAO resources closed");
            }
            
            System.out.println("🛑 SignupService cleanup complete");
        } catch (Exception e) {
            System.err.println("❌ Error during cleanup: " + e.getMessage());
        }
    }
}