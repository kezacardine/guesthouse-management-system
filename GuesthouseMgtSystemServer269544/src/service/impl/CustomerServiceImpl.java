package service.impl;

import service.CustomerService;
import dao.CustomerDao;
import model.Customer;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import model.RoomTbl;

/**
 * Implementation of CustomerService interface
 * Contains business logic for customer operations
 * Extends UnicastRemoteObject for RMI support
 */
public class CustomerServiceImpl extends UnicastRemoteObject implements CustomerService {
    
    private CustomerDao customerDao;
    
    public CustomerServiceImpl() throws RemoteException {
        super();
        this.customerDao = new CustomerDao();
    }
    
    @Override
    public boolean createCustomer(Customer customer) throws RemoteException {
        try {
            // Validate customer before creating
            if (!validateCustomer(customer)) {
                return false;
            }
            
            // Check if phone number already exists
            if (isPhoneNumberExists(customer.getCustPhone())) {
                System.out.println("Phone number already exists");
                return false;
            }
            
            int result = customerDao.createCustomer(customer);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean updateCustomer(Customer customer) throws RemoteException {
        try {
            // Validate customer before updating
            if (!validateCustomer(customer)) {
                return false;
            }
            
            // Check if customer exists
            if (!customerDao.customerIdExists(customer.getCustNum())) {
                System.out.println("Customer does not exist");
                return false;
            }
            
            // Check if phone number already exists for another customer
            Customer existingCustomerWithPhone = customerDao.findCustomerByPhone(customer.getCustPhone());
            if (existingCustomerWithPhone != null && 
                existingCustomerWithPhone.getCustNum() != customer.getCustNum()) {
                System.out.println("Phone number already exists for another customer");
                return false;
            }
            
            int result = customerDao.updateCustomer(customer);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean deleteCustomer(int customerId) throws RemoteException {
        try {
            // Check if customer exists
            if (!customerDao.customerIdExists(customerId)) {
                System.out.println("Customer does not exist");
                return false;
            }
            
            int result = customerDao.deleteCustomer(customerId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
public Customer findCustomerById(int customerId) throws RemoteException {
    try {
        Customer hibernateCustomer = customerDao.findCustomerByNumber(customerId);
        
        if (hibernateCustomer == null) {
            return null;
        }
        
        // Create a simple customer object for RMI
        Customer simpleCustomer = new Customer();
        simpleCustomer.setCustNum(hibernateCustomer.getCustNum());
        simpleCustomer.setCustName(hibernateCustomer.getCustName());
        simpleCustomer.setCustPhone(hibernateCustomer.getCustPhone());
        simpleCustomer.setCustGen(hibernateCustomer.getCustGen());
        simpleCustomer.setCustAdd(hibernateCustomer.getCustAdd());
        simpleCustomer.setCustDob(hibernateCustomer.getCustDob());
        
        return simpleCustomer;
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
    
    @Override
public List<Customer> getAllCustomers() throws RemoteException {
    try {
        List<Customer> hibernateCustomers = customerDao.findAllCustomers();
        
        if (hibernateCustomers == null) {
            return null;
        }
        
        // Convert Hibernate entities to simple Customer objects for RMI
        List<Customer> simpleCustomers = new ArrayList<>();
        
        for (Customer hibernateCustomer : hibernateCustomers) {
            // Create a new customer object with only basic data (no collections)
            Customer simpleCustomer = new Customer();
            simpleCustomer.setCustNum(hibernateCustomer.getCustNum());
            simpleCustomer.setCustName(hibernateCustomer.getCustName());
            simpleCustomer.setCustPhone(hibernateCustomer.getCustPhone());
            simpleCustomer.setCustGen(hibernateCustomer.getCustGen());
            simpleCustomer.setCustAdd(hibernateCustomer.getCustAdd());
            simpleCustomer.setCustDob(hibernateCustomer.getCustDob());
            
            // Don't set collections (bookings, preferredRooms, signup) to avoid serialization issues
            
            simpleCustomers.add(simpleCustomer);
        }
        
        return simpleCustomers;
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
    
    @Override
public List<Customer> findCustomersByName(String name) throws RemoteException {
    try {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty");
            return null;
        }
        
        List<Customer> hibernateCustomers = customerDao.findCustomersByName(name.trim());
        
        if (hibernateCustomers == null) {
            return null;
        }
        
        // Convert to simple customer objects
        List<Customer> simpleCustomers = new ArrayList<>();
        for (Customer hibernateCustomer : hibernateCustomers) {
            Customer simpleCustomer = new Customer();
            simpleCustomer.setCustNum(hibernateCustomer.getCustNum());
            simpleCustomer.setCustName(hibernateCustomer.getCustName());
            simpleCustomer.setCustPhone(hibernateCustomer.getCustPhone());
            simpleCustomer.setCustGen(hibernateCustomer.getCustGen());
            simpleCustomer.setCustAdd(hibernateCustomer.getCustAdd());
            simpleCustomer.setCustDob(hibernateCustomer.getCustDob());
            
            simpleCustomers.add(simpleCustomer);
        }
        
        return simpleCustomers;
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}

@Override
public Customer findCustomerByPhone(String phone) throws RemoteException {
    try {
        if (phone == null || phone.trim().isEmpty()) {
            System.out.println("Phone number cannot be empty");
            return null;
        }
        
        Customer hibernateCustomer = customerDao.findCustomerByPhone(phone.trim());
        
        if (hibernateCustomer == null) {
            return null;
        }
        
        // Create simple customer object
        Customer simpleCustomer = new Customer();
        simpleCustomer.setCustNum(hibernateCustomer.getCustNum());
        simpleCustomer.setCustName(hibernateCustomer.getCustName());
        simpleCustomer.setCustPhone(hibernateCustomer.getCustPhone());
        simpleCustomer.setCustGen(hibernateCustomer.getCustGen());
        simpleCustomer.setCustAdd(hibernateCustomer.getCustAdd());
        simpleCustomer.setCustDob(hibernateCustomer.getCustDob());
        
        return simpleCustomer;
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
    
    @Override
    public boolean isCustomerExists(int customerId) throws RemoteException {
        try {
            return customerDao.customerIdExists(customerId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean validateCustomer(Customer customer) throws RemoteException {
        if (customer == null) {
            System.out.println("Customer cannot be null");
            return false;
        }
        
        if (customer.getCustName() == null || customer.getCustName().trim().isEmpty()) {
            System.out.println("Customer name cannot be empty");
            return false;
        }
        
        if (customer.getCustPhone() == null || customer.getCustPhone().trim().isEmpty()) {
            System.out.println("Customer phone cannot be empty");
            return false;
        }
        
        // Validate phone number format (basic validation)
        String phone = customer.getCustPhone().trim();
        if (!phone.matches("\\d{10,15}")) {
            System.out.println("Invalid phone number format (should be 10-15 digits)");
            return false;
        }
        
        if (customer.getCustGen() == null || customer.getCustGen().trim().isEmpty()) {
            System.out.println("Customer gender cannot be empty");
            return false;
        }
        
        // Validate gender values
        String gender = customer.getCustGen().trim().toLowerCase();
        if (!gender.equals("male") && !gender.equals("female") && !gender.equals("other")) {
            System.out.println("Gender must be Male, Female, or Other");
            return false;
        }
        
        if (customer.getCustAdd() == null || customer.getCustAdd().trim().isEmpty()) {
            System.out.println("Customer address cannot be empty");
            return false;
        }
        
        if (customer.getCustDob() == null) {
            System.out.println("Customer date of birth cannot be null");
            return false;
        }
        
        return true;
    }
    
    @Override
    public boolean isPhoneNumberExists(String phone) throws RemoteException {
        try {
            if (phone == null || phone.trim().isEmpty()) {
                return false;
            }
            
            Customer customer = customerDao.findCustomerByPhone(phone.trim());
            return customer != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public int getTotalCustomersCount() throws RemoteException {
        try {
            List<Customer> customers = customerDao.findAllCustomers();
            return customers != null ? customers.size() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    // Cleanup method to close DAO resources
    public void cleanup() {
        if (customerDao != null) {
            customerDao.closeSessionFactory();
        }
    }

    @Override
    public List<Customer> getCustomersWhoPreferRoom(int roomId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public int getPreferenceCount(int roomId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<RoomTbl> getCustomerPreferredRooms(int customerId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean addRoomPreference(int customerId, int roomId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean removeRoomPreference(int customerId, int roomId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}