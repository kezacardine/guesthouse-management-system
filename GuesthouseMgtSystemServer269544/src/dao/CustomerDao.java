package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.Query;
import model.Customer;
import java.util.List;

public class CustomerDao {
    
    private SessionFactory sessionFactory;
    
    public CustomerDao() {
        try {
            // Initialize SessionFactory
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Create a customer
    public int createCustomer(Customer customerObj) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.save(customerObj);
            transaction.commit();
            return 1; // Success
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return 0; // Failure
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Update a customer
    public int updateCustomer(Customer customerObj) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.update(customerObj);
            transaction.commit();
            return 1; // Success
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return 0; // Failure
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Delete a customer
    public int deleteCustomer(int custNum) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            Customer customer = (Customer) session.get(Customer.class, custNum);
            if (customer != null) {
                session.delete(customer);
                transaction.commit();
                return 1; // Success
            } else {
                transaction.rollback();
                return 0; // Customer not found
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return 0; // Failure
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find customer by number
    public Customer findCustomerByNumber(int custNum) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            return (Customer) session.get(Customer.class, custNum);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find all customers
    @SuppressWarnings("unchecked")
    public List<Customer> findAllCustomers() {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery("FROM Customer");
            return (List<Customer>) query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Check if customer ID exists
    public boolean customerIdExists(int customerId) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "SELECT COUNT(*) FROM Customer WHERE custNum = :customerId");
            query.setParameter("customerId", customerId);
            Long count = (Long) query.uniqueResult();
            return count > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find customer by name (additional method)
    @SuppressWarnings("unchecked")
    public List<Customer> findCustomersByName(String name) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM Customer WHERE custName LIKE :name");
            query.setParameter("name", "%" + name + "%");
            return (List<Customer>) query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find customer by phone (additional method)
    public Customer findCustomerByPhone(String phone) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM Customer WHERE custPhone = :phone");
            query.setParameter("phone", phone);
            return (Customer) query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Close SessionFactory
    public void closeSessionFactory() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}