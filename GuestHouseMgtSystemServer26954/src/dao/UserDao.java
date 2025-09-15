/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;


import java.util.Date;
import java.util.List;
import model.User;


import org.hibernate.Session;
import org.hibernate.Transaction;



/**
 *
 * @author Hp
 */
public class UserDao {
    public User registerUser(User theUser){
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(theUser);
            tr.commit();
            ss.close();
            return theUser;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    } 
    
    public List<User> allcourses(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<User> theUsers = ss.createQuery("select theUser from User theUser").list();
            ss.close();
            return theUsers;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    
    } 
    
        public User deleteUser(User theUser){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.delete(theUser);
    tr.commit();
    ss.close();
    return theUser;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
    
   public User findUserById(User theUser){
       try {
           Session ss = HibernateUtil.getSessionFactory().openSession();
           User theUsers =(User) ss.createQuery("SELECT theUser FROM User theUser WHERE theUser.userId"+theUser.getUserId());
           ss.close();
           return theUsers;
       } catch (Exception ex) {
           ex.printStackTrace();
       }
        return null;
   }
   
     public User updateUser(User theUser){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.update(theUser);
    tr.commit();
    ss.close();
    return theUser;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }

  
    public User login(String username, String password) {
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            User theUser = (User) ss.createQuery("FROM User WHERE username = :username AND password = :password")
                .setParameter("username", username)
                .setParameter("password", password)
                .uniqueResult();
            ss.close();
            return theUser;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
}