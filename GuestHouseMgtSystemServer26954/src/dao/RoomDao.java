/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
 /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;


import java.util.List;
import model.Room;


import org.hibernate.Session;
import org.hibernate.Transaction;



/**
 *
 * @author Hp
 */
public class RoomDao {
    public Room registerRoom(Room theRoom){
        try {
            Session ss = HibernateUtil.getSessionFactory().openSession();
            Transaction tr = ss.beginTransaction();
            ss.save(theRoom);
            tr.commit();
            ss.close();
            return theRoom;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    } 
    
    public List<Room> allcourses(){
        try {
            Session ss= HibernateUtil.getSessionFactory().openSession();
            List<Room> theRooms = ss.createQuery("select theRoom from Room theRoom").list();
            ss.close();
            return theRooms;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    
    } 
    
        public Room deleteRoom(Room theRoom){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.delete(theRoom);
    tr.commit();
    ss.close();
    return theRoom;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
    
   public Room findRoomById(Room theRoom){
       try {
           Session ss = HibernateUtil.getSessionFactory().openSession();
           Room theRooms =(Room) ss.createQuery("SELECT theRoom FROM Room theRoom WHERE theRoom.roomNumber"+theRoom.getRoomNumber());
           ss.close();
           return theRooms;
       } catch (Exception ex) {
           ex.printStackTrace();
       }
        return null;
   }
   
     public Room updateRoom(Room theRoom){
        try {
             Session ss = HibernateUtil.getSessionFactory().openSession();
    Transaction tr = ss.beginTransaction();
    ss.update(theRoom);
    tr.commit();
    ss.close();
    return theRoom;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
        }
}

