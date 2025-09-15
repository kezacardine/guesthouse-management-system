package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.User;

/**
 * Remote interface for User service using RMI
 * @author Hp
 */
public interface UserService extends Remote {
    
    // EXISTING METHODS - Keep these as they are
    User recordUser(User userObj) throws RemoteException;
    User updateUser(User userObj) throws RemoteException;
    User deleteUser(User userObj) throws RemoteException;
    User findUserById(User userObj) throws RemoteException;
    List<User> allUsers() throws RemoteException;
    
    // NEW METHODS FOR ACCOUNT CREATION
    User createAccount(User userObj) throws RemoteException;
    boolean isEmailExists(String email) throws RemoteException;
    String generateUsername(String firstName, String lastName) throws RemoteException;
    User loginUser(String email, String password) throws RemoteException;
}