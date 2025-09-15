package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.Query;
import model.Booking;
import java.util.List;

public class BookingDao {
    
    private SessionFactory sessionFactory;
    
    public BookingDao() {
        try {
            // Initialize SessionFactory
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Create a booking
    public int createBooking(Booking bookingObj) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.save(bookingObj);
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
    
    // Update a booking
    public int updateBooking(Booking bookingObj) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.update(bookingObj);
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
    
    // Delete a booking by RNum
    public int deleteBooking(int rNum) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            Booking booking = (Booking) session.get(Booking.class, rNum);
            if (booking != null) {
                session.delete(booking);
                transaction.commit();
                return 1; // Success
            } else {
                transaction.rollback();
                return 0; // Booking not found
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
    
    // Find a booking by RNum
    public Booking findBookingByRNum(int rNum) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            return (Booking) session.get(Booking.class, rNum);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find all bookings
   @SuppressWarnings("unchecked")
public List<Booking> findAllBookings() {
    Session session = null;
    try {
        session = sessionFactory.openSession();
        
        // Use JOIN FETCH to eagerly load the relationships
        Query query = session.createQuery(
            "SELECT DISTINCT b FROM Booking b " +
            "LEFT JOIN FETCH b.customer " +
            "LEFT JOIN FETCH b.room"
        );
        
        List<Booking> bookings = (List<Booking>) query.list();
        
        // Force initialization of any remaining lazy properties
        for (Booking booking : bookings) {
            if (booking.getCustomer() != null) {
                // Access properties to initialize them
                booking.getCustomer().getCustName();
            }
            if (booking.getRoom() != null) {
                // Access properties to initialize them
                booking.getRoom().getrName();
            }
        }
        
        return bookings;
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    } finally {
        if (session != null) {
            session.close();
        }
    }
}
    
    // Check if booking ID exists
    public boolean bookingIdExists(int bookingId) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "SELECT COUNT(*) FROM Booking WHERE RNum = :bookingId");
            query.setParameter("bookingId", bookingId);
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
    
    // Find bookings by customer
    @SuppressWarnings("unchecked")
    public List<Booking> findBookingsByCustomer(int customerId) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM Booking b WHERE b.customer.custNum = :customerId");
            query.setParameter("customerId", customerId);
            return (List<Booking>) query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find bookings by room
    @SuppressWarnings("unchecked")
    public List<Booking> findBookingsByRoom(int roomId) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM Booking b WHERE b.room.rNum = :roomId");
            query.setParameter("roomId", roomId);
            return (List<Booking>) query.list();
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