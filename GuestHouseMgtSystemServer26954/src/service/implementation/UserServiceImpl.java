package service.implementation;

import dao.UserDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.User;
import service.UserService;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

/**
 * @author Hp
 */
public class UserServiceImpl extends UnicastRemoteObject implements UserService {
    
    public UserServiceImpl() throws RemoteException {};
    
    UserDao dao = new UserDao();
    
    @Override
    public User recordUser(User userObj) throws RemoteException {
        return dao.registerUser(userObj);
    }
    
    @Override
    public User updateUser(User userObj) throws RemoteException {
        return dao.updateUser(userObj);
    }
    
    @Override
    public User deleteUser(User userObj) throws RemoteException {
        return dao.deleteUser(userObj);
    }
    
    @Override
    public User findUserById(User userObj) throws RemoteException {
        return dao.findUserById(userObj);
    }
    
    @Override
    public List<User> allUsers() throws RemoteException {
        return dao.allcourses();
    }
    
    @Override
    public User createAccount(User userObj) throws RemoteException {
        try {
            if (isEmailExists(userObj.getEmail())) {
                throw new RemoteException("Email already exists");
            }
            
            String hashedPassword = hashPassword(userObj.getPassword());
            userObj.setPassword(hashedPassword);
            
            return dao.registerUser(userObj);
            
        } catch (Exception e) {
            throw new RemoteException("Failed to create account: " + e.getMessage());
        }
    }
    
    @Override
public boolean isEmailExists(String email) throws RemoteException {
    try {
        List<User> users = dao.allcourses();
        if (users != null) {
            for (User user : users) {
                if (user.getEmail() != null && 
                    user.getEmail().trim().equalsIgnoreCase(email.trim())) {
                    return true;
                }
            }
        }
        return false;
    } catch (Exception e) {
        // Log the error but don't send Hibernate exceptions to client
        System.err.println("Error checking email existence: " + e.getMessage());
        e.printStackTrace();
        
        // Return false as safe default (allow account creation to proceed)
        return false;
    }
}


  
    @Override
    public String generateUsername(String firstName, String lastName) throws RemoteException {
        return (firstName + lastName).toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
    }
    
    @Override
    public User loginUser(String email, String password) throws RemoteException {
        try {
            String hashedPassword = hashPassword(password);
            
            List<User> users = dao.allcourses();
            if (users != null) {
                for (User user : users) {
                    if (user.getEmail() != null && 
                        user.getEmail().equalsIgnoreCase(email) &&
                        user.getPassword() != null &&
                        user.getPassword().equals(hashedPassword)) {
                        return user;
                    }
                }
            }
            return null;
            
        } catch (Exception e) {
            throw new RemoteException("Login failed: " + e.getMessage());
        }
    }
    
    private String hashPassword(String password) throws Exception {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new Exception("Error hashing password");
        }
    }
}