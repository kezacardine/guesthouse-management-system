/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.Query;
import model.EmailOTP;
import java.time.LocalDateTime;
import java.util.List;
/**
 *
 * @author Hp
 */
public class EmailOTPDao {
 private SessionFactory sessionFactory;
    
    public EmailOTPDao() {
        try {
            // Initialize SessionFactory (reuse existing configuration)
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Saves OTP to database
     * @param emailOTP The OTP object to save
     * @return number of rows affected (1 if successful, 0 if failed)
     */
    public int saveOTP(EmailOTP emailOTP) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.save(emailOTP);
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
     * Gets the latest active OTP for an email and purpose
     * @param email The user's email
     * @param purpose The purpose of OTP
     * @return EmailOTP object if found, null otherwise
     */
    public EmailOTP getLatestOTP(String email, String purpose) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM EmailOTP WHERE email = :email AND purpose = :purpose " +
                "AND isActive = true ORDER BY createdAt DESC"
            );
            query.setParameter("email", email);
            query.setParameter("purpose", purpose);
            query.setMaxResults(1);
            
            return (EmailOTP) query.uniqueResult();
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
     * Updates OTP record
     * @param emailOTP The OTP object to update
     * @return number of rows affected
     */
    public int updateOTP(EmailOTP emailOTP) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.update(emailOTP);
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
     * Deactivates all OTPs for a specific email and purpose
     * @param email The user's email
     * @param purpose The purpose of OTP
     * @return number of rows affected
     */
    public int deactivateOTPs(String email, String purpose) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            Query query = session.createQuery(
                "UPDATE EmailOTP SET isActive = false WHERE email = :email AND purpose = :purpose"
            );
            query.setParameter("email", email);
            query.setParameter("purpose", purpose);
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
     * Verifies OTP code
     * @param email The user's email
     * @param otpCode The OTP code to verify
     * @param purpose The purpose of OTP
     * @return EmailOTP object if valid, null otherwise
     */
    public EmailOTP verifyOTPCode(String email, String otpCode, String purpose) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM EmailOTP WHERE email = :email AND otpCode = :otpCode " +
                "AND purpose = :purpose AND isActive = true AND isVerified = false"
            );
            query.setParameter("email", email);
            query.setParameter("otpCode", otpCode);
            query.setParameter("purpose", purpose);
            
            return (EmailOTP) query.uniqueResult();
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
     * Marks OTP as verified
     * @param otpId The OTP ID to mark as verified
     * @return number of rows affected
     */
    public int markOTPAsVerified(int otpId) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            Query query = session.createQuery(
                "UPDATE EmailOTP SET isVerified = true WHERE otpId = :otpId"
            );
            query.setParameter("otpId", otpId);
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
     * Cleans up expired OTPs (should be called periodically)
     * @return number of expired OTPs cleaned up
     */
    public int cleanupExpiredOTPs() {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            Query query = session.createQuery(
                "UPDATE EmailOTP SET isActive = false WHERE expiresAt < :now AND isActive = true"
            );
            query.setParameter("now", LocalDateTime.now());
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
     * Gets count of active OTPs for an email (to prevent spam)
     * @param email The user's email
     * @return count of active OTPs
     */
    public long getActiveOTPCount(String email) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "SELECT COUNT(*) FROM EmailOTP WHERE email = :email AND isActive = true " +
                "AND expiresAt > :now"
            );
            query.setParameter("email", email);
            query.setParameter("now", LocalDateTime.now());
            
            return (Long) query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    /**
     * Gets all OTP attempts for an email within time period (for rate limiting)
     * @param email The user's email
     * @param minutesBack How many minutes back to check
     * @return count of OTP attempts
     */
    public long getOTPAttemptsInPeriod(String email, int minutesBack) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "SELECT COUNT(*) FROM EmailOTP WHERE email = :email " +
                "AND createdAt > :timeLimit"
            );
            query.setParameter("email", email);
            query.setParameter("timeLimit", LocalDateTime.now().minusMinutes(minutesBack));
            
            return (Long) query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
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
