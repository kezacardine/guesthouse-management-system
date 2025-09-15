 /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;


import java.util.List;
import model.Employee;


import org.hibernate.Session;
import org.hibernate.Transaction;



/**
 *
 * @author Hp
 */
public class EmployeeDao {
    public Employee registerEmployee(Employee theEmployee){
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(theEmployee);
            tr.commit();
            ss.close();
            return theEmployee;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    } 
    
    public List<Employee> allcourses(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Employee> theEmployees = ss.createQuery("select theEmployee from Employee theEmployee").list();
            ss.close();
            return theEmployees;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    
    } 
    
        public Employee deleteEmployee(Employee theEmployee){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.delete(theEmployee);
    tr.commit();
    ss.close();
    return theEmployee;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
    
   public Employee findEmployeeById(Employee theEmployee){
       try {
           Session ss = HibernateUtil.getSessionFactory().openSession();
Employee theEmployees = (Employee) ss.createQuery("SELECT theEmployee FROM Employee theEmployee WHERE theEmployee.firstName = :name OR theEmployee.lastName = :name")
    .setParameter("name", theEmployee.getFirstName()) // Assuming you're using firstName field to hold the search term
    .uniqueResult();           ss.close();
           return theEmployees;
       } catch (Exception ex) {
           ex.printStackTrace();
       }
        return null;
   }
   
     public Employee updateEmployee(Employee theEmployee){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.update(theEmployee);
    tr.commit();
    ss.close();
    return theEmployee;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
}
