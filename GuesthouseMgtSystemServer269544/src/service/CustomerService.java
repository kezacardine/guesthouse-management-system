package service;

import model.Customer;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.RoomTbl;

/**
 * Service interface for Customer operations
 * Defines business logic methods for customer management
 * Extends Remote for RMI functionality
 */
public interface CustomerService extends Remote {
    
    /**
     * Creates a new customer
     * @param customer The customer object to create
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean createCustomer(Customer customer) throws RemoteException;
    
    /**
     * Updates an existing customer
     * @param customer The customer object with updated information
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean updateCustomer(Customer customer) throws RemoteException;
    
    /**
     * Deletes a customer by ID
     * @param customerId The ID of the customer to delete
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean deleteCustomer(int customerId) throws RemoteException;
    
    /**
     * Finds a customer by ID
     * @param customerId The ID of the customer to find
     * @return The customer object if found, null otherwise
     * @throws RemoteException if RMI communication fails
     */
    Customer findCustomerById(int customerId) throws RemoteException;
    
    /**
     * Retrieves all customers
     * @return List of all customers
     * @throws RemoteException if RMI communication fails
     */
    List<Customer> getAllCustomers() throws RemoteException;
    
    /**
     * Finds customers by name (partial match)
     * @param name The name to search for
     * @return List of customers matching the name
     * @throws RemoteException if RMI communication fails
     */
    List<Customer> findCustomersByName(String name) throws RemoteException;
    
    /**
     * Finds a customer by phone number
     * @param phone The phone number to search for
     * @return The customer object if found, null otherwise
     * @throws RemoteException if RMI communication fails
     */
    Customer findCustomerByPhone(String phone) throws RemoteException;
    
    /**
     * Checks if a customer ID exists
     * @param customerId The customer ID to check
     * @return true if exists, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean isCustomerExists(int customerId) throws RemoteException;
    
    /**
     * Validates customer data before creating/updating
     * @param customer The customer to validate
     * @return true if valid, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean validateCustomer(Customer customer) throws RemoteException;
    
    /**
     * Checks if phone number is already registered
     * @param phone The phone number to check
     * @return true if phone exists, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean isPhoneNumberExists(String phone) throws RemoteException;
    
    /**
     * Gets customer statistics
     * @return Total number of customers
     * @throws RemoteException if RMI communication fails
     */
    int getTotalCustomersCount() throws RemoteException;
    List<Customer> getCustomersWhoPreferRoom(int roomId) throws RemoteException;
int getPreferenceCount(int roomId) throws RemoteException; // How many customers prefer this room
List<RoomTbl> getCustomerPreferredRooms(int customerId) throws RemoteException;
boolean addRoomPreference(int customerId, int roomId) throws RemoteException;
boolean removeRoomPreference(int customerId, int roomId) throws RemoteException;
}