/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.CustomerDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Customer;
import service.CustomerService;

/**
 *
 * @author Hp
 */
public class CustomerServiceImpl extends UnicastRemoteObject implements CustomerService{
    
    public CustomerServiceImpl() throws RemoteException {};
    
    CustomerDao dao = new CustomerDao();

    @Override
    public Customer recordCustomer(Customer customerObj) throws RemoteException {
        return dao.registerCustomer(customerObj);
    }

    @Override
    public Customer updateCustomer(Customer customerObj) throws RemoteException {
        return dao.updateCustomer(customerObj);
    }

    @Override
    public Customer deleteCustomer(Customer customerObj) throws RemoteException {
        return dao.deleteCustomer(customerObj);
    }

    @Override
    public Customer findCustomerbyName(Customer customerObj) throws RemoteException {
        return dao.findCustomerById(customerObj);
    }

    @Override
    public List<Customer> allCustomers() throws RemoteException {
        return dao.allcourses();
    }
    
}
