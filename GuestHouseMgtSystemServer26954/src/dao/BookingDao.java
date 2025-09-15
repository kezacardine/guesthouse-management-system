 /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;


import java.util.List;
import model.Booking;


import org.hibernate.Session;
import org.hibernate.Transaction;



/**
 *
 * @author Hp
 */
public class BookingDao {
    public Booking registerBooking(Booking theBooking){
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(theBooking);
            tr.commit();
            ss.close();
            return theBooking;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    } 
    
    public List<Booking> allcourses(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Booking> theBookings = ss.createQuery("select theBooking from Booking theBooking").list();
            ss.close();
            return theBookings;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    
    } 
    
        public Booking deleteBooking(Booking theBooking){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.delete(theBooking);
    tr.commit();
    ss.close();
    return theBooking;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
    
   public Booking findBookingById(Booking theBooking){
       try {
           Session ss = HibernateUtil.getSessionFactory().openSession();
           Booking theBookings =(Booking) ss.createQuery("SELECT theBooking FROM Booking theBooking WHERE theBooking.id"+theBooking.getBookingId());
           ss.close();
           return theBookings;
       } catch (Exception ex) {
           ex.printStackTrace();
       }
        return null;
   }
   
     public Booking updateBooking(Booking theBooking){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.update(theBooking);
    tr.commit();
    ss.close();
    return theBooking;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
}
