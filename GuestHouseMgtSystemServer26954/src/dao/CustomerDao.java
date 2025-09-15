 /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;


import java.util.List;
import model.Customer;


import org.hibernate.Session;
import org.hibernate.Transaction;



/**
 *
 * @author Hp
 */
public class CustomerDao {
    public Customer registerCustomer(Customer theCustomer){
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(theCustomer);
            tr.commit();
            ss.close();
            return theCustomer;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    } 
    
    public List<Customer> allcourses(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Customer> theCustomers = ss.createQuery("select theCustomer from Customer theCustomer").list();
            ss.close();
            return theCustomers;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    
    } 
    
        public Customer deleteCustomer(Customer theCustomer){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.delete(theCustomer);
    tr.commit();
    ss.close();
    return theCustomer;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
    
   public Customer findCustomerById(Customer theCustomer){
       try {
           Session ss = HibernateUtil.getSessionFactory().openSession();
Customer theCustomers = (Customer) ss.createQuery("SELECT theCustomer FROM Customer theCustomer WHERE theCustomer.firstName = :name OR theCustomer.lastName = :name")
    .setParameter("name", theCustomer.getFirstName()) // Assuming you're using firstName field to hold the search term
    .uniqueResult();
    ss.close();
           return theCustomers;
       } catch (Exception ex) {
           ex.printStackTrace();
       }
        return null;
   }
   
     public Customer updateCustomer(Customer theCustomer){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.update(theCustomer);
    tr.commit();
    ss.close();
    return theCustomer;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
}
