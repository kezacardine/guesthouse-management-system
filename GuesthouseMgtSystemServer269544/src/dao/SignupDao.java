package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
//import org.hibernate.query.Query;
import org.hibernate.*;
import model.Signup;
import java.util.List;

public class SignupDao {
    
    private SessionFactory sessionFactory;
    
    public SignupDao() {
        try {
            // Initialize SessionFactory
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Creates a new user account in the database
     * @param user The signup object containing user details
     * @return number of rows affected (1 if successful, 0 if failed)
     */
    public int registerUser(Signup user) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.save(user);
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
    
    /**
     * Checks if an email already exists in the database
     * @param email The email to check
     * @return true if email exists, false otherwise
     */
    public boolean checkEmailExists(String email) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "SELECT COUNT(*) FROM Signup WHERE email = :email");
            query.setParameter("email", email);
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
    
    /**
     * Authenticates a user based on email and password
     * @param email The user's email
     * @param password The user's password
     * @return signup object with user details if authentication succeeds, null otherwise
     */
    public Signup authenticateUser(String email, String password) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM Signup WHERE email = :email AND password = :password");
            query.setParameter("email", email);
            query.setParameter("password", password);
            
            Signup user = (Signup) query.uniqueResult();
            if (user != null) {
                // Don't store password in memory for security
                user.setPassword("");
            }
            return user;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    /**
     * Updates user information in the database
     * @param user The signup object containing updated user details
     * @return number of rows affected (1 if successful, 0 if failed)
     */
    public int updateUser(Signup user) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.update(user);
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
    
    /**
     * Deletes a user from the database
     * @param email The email of the user to delete
     * @return number of rows affected (1 if successful, 0 if failed)
     */
    public int deleteUser(String email) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            Query query = session.createQuery("DELETE FROM Signup WHERE email = :email");
            query.setParameter("email", email);
            int result = query.executeUpdate();
            
            transaction.commit();
            return result;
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
    
    /**
     * Retrieves a user by email
     * @param email The email of the user to retrieve
     * @return signup object with user details if found, null otherwise
     */
    public Signup getUserByEmail(String email) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM Signup WHERE email = :email");
            query.setParameter("email", email);
            
            Signup user = (Signup) query.uniqueResult();
            if (user != null) {
                // Don't store password in memory for security
                user.setPassword("");
            }
            return user;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    /**
     * Retrieves all users (additional method)
     * @return List of all signup objects
     */
    public List<Signup> getAllUsers() {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery("FROM Signup");
            List<Signup> users = query.list();
            
            // Clear passwords for security
            for (Signup user : users) {
                user.setPassword("");
            }
            return users;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    /**
     * Update password only (additional method)
     * @param email The user's email
     * @param newPassword The new password
     * @return number of rows affected (1 if successful, 0 if failed)
     */
    public int updatePassword(String email, String newPassword) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            Query query = session.createQuery(
                "UPDATE Signup SET password = :newPassword WHERE email = :email");
            query.setParameter("newPassword", newPassword);
            query.setParameter("email", email);
            int result = query.executeUpdate();
            
            transaction.commit();
            return result;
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
    
    // Close SessionFactory
    public void closeSessionFactory() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}