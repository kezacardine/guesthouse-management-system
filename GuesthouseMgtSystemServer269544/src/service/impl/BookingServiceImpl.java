package service.impl;

import service.BookingService;
import dao.BookingDao;
import dao.CustomerDao;
import dao.RoomTblDao;
import model.Booking;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import model.Customer;
import model.RoomTbl;

/**
 * Implementation of BookingService interface
 * Contains business logic for booking operations
 * Extends UnicastRemoteObject for RMI support
 */
public class BookingServiceImpl extends UnicastRemoteObject implements BookingService {
    
    private BookingDao bookingDao;
    private CustomerDao customerDao;
    private RoomTblDao roomDao;
    
    public BookingServiceImpl() throws RemoteException {
        super();
        this.bookingDao = new BookingDao();
        this.customerDao = new CustomerDao();
        this.roomDao = new RoomTblDao();
    }
    
//    @Override
//    public boolean createBooking(Booking booking) throws RemoteException {
//        try {
//            // Validate booking before creating
//            if (!validateBooking(booking)) {
//                return false;
//            }
//            
//            // Check if customer exists
//            if (!customerDao.customerIdExists(booking.getCustomer().getCustNum())) {
//                System.out.println("Customer does not exist");
//                return false;
//            }
//            
//            // Check if room exists and is available
//            if (!roomDao.roomNumberExists(booking.getRoom().getrNum())) {
//                System.out.println("Room does not exist");
//                return false;
//            }
//            
//            int result = bookingDao.createBooking(booking);
//            return result > 0;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
    
    @Override
    public boolean updateBooking(Booking booking) throws RemoteException {
        try {
            // Validate booking before updating
            if (!validateBooking(booking)) {
                return false;
            }
            
            // Check if booking exists
            if (!bookingDao.bookingIdExists(booking.getRNum())) {
                System.out.println("Booking does not exist");
                return false;
            }
            
            int result = bookingDao.updateBooking(booking);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean deleteBooking(int bookingId) throws RemoteException {
        try {
            // Check if booking exists
            if (!bookingDao.bookingIdExists(bookingId)) {
                System.out.println("Booking does not exist");
                return false;
            }
            
            int result = bookingDao.deleteBooking(bookingId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    

    
@Override
public List<Booking> getAllBookings() throws RemoteException {
    try {
        List<Booking> hibernateBookings = bookingDao.findAllBookings();
        
        if (hibernateBookings == null) {
            return null;
        }
        
        // Convert to simple Booking objects for RMI (avoiding lazy loading)
        List<Booking> simpleBookings = new ArrayList<>();
        
        for (Booking hibernateBooking : hibernateBookings) {
            Booking simpleBooking = new Booking();
            simpleBooking.setRNum(hibernateBooking.getRNum());
            simpleBooking.setBdate(hibernateBooking.getBdate());
            simpleBooking.setDuration(hibernateBooking.getDuration());
            simpleBooking.setCost(hibernateBooking.getCost());
            
            // Create simple Customer object
            if (hibernateBooking.getCustomer() != null) {
                Customer simpleCustomer = new Customer();
                simpleCustomer.setCustNum(hibernateBooking.getCustomer().getCustNum());
                simpleCustomer.setCustName(hibernateBooking.getCustomer().getCustName());
                simpleCustomer.setCustPhone(hibernateBooking.getCustomer().getCustPhone());
                simpleCustomer.setCustGen(hibernateBooking.getCustomer().getCustGen());
                simpleCustomer.setCustAdd(hibernateBooking.getCustomer().getCustAdd());
                simpleCustomer.setCustDob(hibernateBooking.getCustomer().getCustDob());
                simpleBooking.setCustomer(simpleCustomer);
            }
            
            // Create simple Room object
            if (hibernateBooking.getRoom() != null) {
                RoomTbl simpleRoom = new RoomTbl();
                simpleRoom.setrNum(hibernateBooking.getRoom().getrNum());
                simpleRoom.setrName(hibernateBooking.getRoom().getrName());
                simpleRoom.setrType(hibernateBooking.getRoom().getrType());
                simpleRoom.setrStatus(hibernateBooking.getRoom().getrStatus());
                simpleRoom.setPrice(hibernateBooking.getRoom().getPrice());
                simpleBooking.setRoom(simpleRoom);
            }
            
            simpleBookings.add(simpleBooking);
        }
        
        return simpleBookings;
    } catch (Exception e) {
        throw new RemoteException("Error retrieving all bookings: " + e.getMessage(), e);
    }
}
    
    @Override
    public List<Booking> getBookingsByCustomer(int customerId) throws RemoteException {
        try {
            // Check if customer exists
            if (!customerDao.customerIdExists(customerId)) {
                System.out.println("Customer does not exist");
                return null;
            }
            
            return bookingDao.findBookingsByCustomer(customerId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<Booking> getBookingsByRoom(int roomId) throws RemoteException {
        try {
            // Check if room exists
            if (!roomDao.roomNumberExists(roomId)) {
                System.out.println("Room does not exist");
                return null;
            }
            
            return bookingDao.findBookingsByRoom(roomId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean isBookingExists(int bookingId) throws RemoteException {
        try {
            return bookingDao.bookingIdExists(bookingId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public double calculateTotalRevenue() throws RemoteException {
        try {
            List<Booking> allBookings = bookingDao.findAllBookings();
            if (allBookings == null || allBookings.isEmpty()) {
                return 0.0;
            }
            
            double totalRevenue = 0.0;
            for (Booking booking : allBookings) {
                totalRevenue += booking.getCost();
            }
            
            return totalRevenue;
        } catch (Exception e) {
            e.printStackTrace();
            return 0.0;
        }
    }
    
    @Override
    public boolean validateBooking(Booking booking) throws RemoteException {
        if (booking == null) {
            System.out.println("Booking cannot be null");
            return false;
        }
        
        if (booking.getCustomer() == null) {
            System.out.println("Customer cannot be null");
            return false;
        }
        
        if (booking.getRoom() == null) {
            System.out.println("Room cannot be null");
            return false;
        }
        
        if (booking.getBdate() == null) {
            System.out.println("Booking date cannot be null");
            return false;
        }
        
        if (booking.getDuration() <= 0) {
            System.out.println("Duration must be greater than 0");
            return false;
        }
        
        if (booking.getCost() < 0) {
            System.out.println("Cost cannot be negative");
            return false;
        }
        
        return true;
    }
    
    // Cleanup method to close DAO resources
    public void cleanup() {
        if (bookingDao != null) {
            bookingDao.closeSessionFactory();
        }
        if (customerDao != null) {
            customerDao.closeSessionFactory();
        }
        if (roomDao != null) {
            roomDao.closeSessionFactory();
        }
    }
   @Override
public Booking findBookingById(int bookingId) throws RemoteException {
    try {
        Booking hibernateBooking = bookingDao.findBookingByRNum(bookingId);
        
        if (hibernateBooking == null) {
            return null;
        }
        
        Booking simpleBooking = new Booking();
        simpleBooking.setRNum(hibernateBooking.getRNum());
        simpleBooking.setBdate(hibernateBooking.getBdate());
        simpleBooking.setDuration(hibernateBooking.getDuration());
        simpleBooking.setCost(hibernateBooking.getCost());
        
        // ADD THIS: Create simple Customer object
        if (hibernateBooking.getCustomer() != null) {
            Customer simpleCustomer = new Customer();
            simpleCustomer.setCustNum(hibernateBooking.getCustomer().getCustNum());
            simpleCustomer.setCustName(hibernateBooking.getCustomer().getCustName());
            simpleCustomer.setCustPhone(hibernateBooking.getCustomer().getCustPhone());
            simpleCustomer.setCustGen(hibernateBooking.getCustomer().getCustGen());
            simpleCustomer.setCustAdd(hibernateBooking.getCustomer().getCustAdd());
            simpleCustomer.setCustDob(hibernateBooking.getCustomer().getCustDob());
            simpleBooking.setCustomer(simpleCustomer);
        }
        
        // ADD THIS: Create simple Room object
        if (hibernateBooking.getRoom() != null) {
            RoomTbl simpleRoom = new RoomTbl();
            simpleRoom.setrNum(hibernateBooking.getRoom().getrNum());
            simpleRoom.setrName(hibernateBooking.getRoom().getrName());
            simpleRoom.setrType(hibernateBooking.getRoom().getrType());
            simpleRoom.setrStatus(hibernateBooking.getRoom().getrStatus());
            simpleRoom.setPrice(hibernateBooking.getRoom().getPrice());
            simpleBooking.setRoom(simpleRoom);
        }
        
        return simpleBooking;
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}
@Override
public boolean createBooking(Booking booking) throws RemoteException {
    try {
        System.out.println("DEBUG: Creating booking...");
        System.out.println("DEBUG: Booking details: " + booking);
        
        // Validate booking before creating
        if (!validateBooking(booking)) {
            System.out.println("DEBUG: Booking validation failed");
            return false;
        }
        System.out.println("DEBUG: Booking validation passed");
        
        // Check if customer exists
        int customerId = booking.getCustomer().getCustNum();
        System.out.println("DEBUG: Checking customer ID: " + customerId);
        if (!customerDao.customerIdExists(customerId)) {
            System.out.println("Customer does not exist: " + customerId);
            return false;
        }
        System.out.println("DEBUG: Customer exists");
        
        // Check if room exists and is available
        int roomId = booking.getRoom().getrNum();
        System.out.println("DEBUG: Checking room ID: " + roomId);
        if (!roomDao.roomNumberExists(roomId)) {
            System.out.println("Room does not exist: " + roomId);
            return false;
        }
        System.out.println("DEBUG: Room exists");
        
        int result = bookingDao.createBooking(booking);
        System.out.println("DEBUG: DAO createBooking returned: " + result);
        return result > 0;
    } catch (Exception e) {
        System.out.println("DEBUG: Exception in createBooking: " + e.getMessage());
        e.printStackTrace();
        return false;
    }
}


}