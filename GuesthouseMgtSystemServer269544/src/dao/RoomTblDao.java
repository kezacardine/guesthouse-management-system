package dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.Query;
import model.RoomTbl;
import java.util.List;

public class RoomTblDao {
    
    private SessionFactory sessionFactory;
    
    public RoomTblDao() {
        try {
            // Initialize SessionFactory
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Create a room
    public int createRoom(RoomTbl roomObj) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.save(roomObj);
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
    
    // Update a room
    public int updateRoom(RoomTbl roomObj) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            session.update(roomObj);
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
    
    // Delete a room
    public int deleteRoom(int rNum) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            RoomTbl room = (RoomTbl) session.get(RoomTbl.class, rNum);
            if (room != null) {
                session.delete(room);
                transaction.commit();
                return 1; // Success
            } else {
                transaction.rollback();
                return 0; // Room not found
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
    
    // Find room by number
    public RoomTbl findRoomByNumber(int rNum) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            return (RoomTbl) session.get(RoomTbl.class, rNum);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find rooms by category
    @SuppressWarnings("unchecked")
    public List<RoomTbl> findRoomsByCategory(String category) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM RoomTbl WHERE rType = :category");
            query.setParameter("category", category);
            return (List<RoomTbl>) query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find rooms by status
    @SuppressWarnings("unchecked")
    public List<RoomTbl> findRoomsByStatus(String status) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM RoomTbl WHERE rStatus = :status");
            query.setParameter("status", status);
            return (List<RoomTbl>) query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find all rooms
    @SuppressWarnings("unchecked")
    public List<RoomTbl> findAllRooms() {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery("FROM RoomTbl");
            return (List<RoomTbl>) query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Check if room number exists
    public boolean roomNumberExists(int roomNumber) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "SELECT COUNT(*) FROM RoomTbl WHERE rNum = :roomNumber");
            query.setParameter("roomNumber", roomNumber);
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
    
    // Find available rooms (additional method)
    @SuppressWarnings("unchecked")
    public List<RoomTbl> findAvailableRooms() {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM RoomTbl WHERE rStatus = 'Available'");
            return (List<RoomTbl>) query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Find rooms by price range (additional method)
    @SuppressWarnings("unchecked")
    public List<RoomTbl> findRoomsByPriceRange(int minPrice, int maxPrice) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery(
                "FROM RoomTbl WHERE price BETWEEN :minPrice AND :maxPrice");
            query.setParameter("minPrice", minPrice);
            query.setParameter("maxPrice", maxPrice);
            return (List<RoomTbl>) query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Update room status (additional method)
    public int updateRoomStatus(int rNum, String newStatus) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            Query query = session.createQuery(
                "UPDATE RoomTbl SET rStatus = :newStatus WHERE rNum = :rNum");
            query.setParameter("newStatus", newStatus);
            query.setParameter("rNum", rNum);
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