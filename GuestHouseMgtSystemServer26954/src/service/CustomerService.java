package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Customer;

/**
 *
 * @author Hp
 */
public interface CustomerService extends Remote{
    Customer recordCustomer(Customer customerObj) throws RemoteException;
    Customer updateCustomer(Customer customerObj) throws RemoteException;
    Customer deleteCustomer(Customer customerObj) throws RemoteException;
    Customer findCustomerbyName(Customer customerObj) throws RemoteException;
    List<Customer> allCustomers() throws RemoteException;
    
}