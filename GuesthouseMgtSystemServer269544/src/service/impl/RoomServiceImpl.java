package service.impl;

import service.RoomService;
import dao.RoomTblDao;
import model.RoomTbl;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import model.Customer;

/**
 * Implementation of RoomService interface
 * Contains business logic for room operations
 * Extends UnicastRemoteObject for RMI support
 */
public class RoomServiceImpl extends UnicastRemoteObject implements RoomService {
    
    private RoomTblDao roomDao;
    
    public RoomServiceImpl() throws RemoteException {
        super();
        this.roomDao = new RoomTblDao();
    }
    
    @Override
    public boolean createRoom(RoomTbl room) throws RemoteException {
        try {
            // Validate room before creating
            if (!validateRoom(room)) {
                return false;
            }
            
            // Check if room number already exists
            if (roomDao.roomNumberExists(room.getrNum())) {
                System.out.println("Room number already exists");
                return false;
            }
            
            int result = roomDao.createRoom(room);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean updateRoom(RoomTbl room) throws RemoteException {
        try {
            // Validate room before updating
            if (!validateRoom(room)) {
                return false;
            }
            
            // Check if room exists
            if (!roomDao.roomNumberExists(room.getrNum())) {
                System.out.println("Room does not exist");
                return false;
            }
            
            int result = roomDao.updateRoom(room);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean deleteRoom(int roomId) throws RemoteException {
        try {
            // Check if room exists
            if (!roomDao.roomNumberExists(roomId)) {
                System.out.println("Room does not exist");
                return false;
            }
            
            int result = roomDao.deleteRoom(roomId);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public RoomTbl findRoomById(int roomId) throws RemoteException {
        try {
            RoomTbl hibernateRoom = roomDao.findRoomByNumber(roomId);
            
            if (hibernateRoom == null) {
                return null;
            }
            
            // Create simple room object for RMI
            RoomTbl simpleRoom = new RoomTbl();
            simpleRoom.setrNum(hibernateRoom.getrNum());
            simpleRoom.setrName(hibernateRoom.getrName());
            simpleRoom.setrType(hibernateRoom.getrType());
            simpleRoom.setrStatus(hibernateRoom.getrStatus());
            simpleRoom.setPrice(hibernateRoom.getPrice());
            
            return simpleRoom;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<RoomTbl> getAllRooms() throws RemoteException {
        try {
            List<RoomTbl> hibernateRooms = roomDao.findAllRooms();
            
            if (hibernateRooms == null) {
                return null;
            }
            
            // Convert to simple RoomTbl objects for RMI
            List<RoomTbl> simpleRooms = new ArrayList<>();
            
            for (RoomTbl hibernateRoom : hibernateRooms) {
                RoomTbl simpleRoom = new RoomTbl();
                simpleRoom.setrNum(hibernateRoom.getrNum());
                simpleRoom.setrName(hibernateRoom.getrName());
                simpleRoom.setrType(hibernateRoom.getrType());
                simpleRoom.setrStatus(hibernateRoom.getrStatus());
                simpleRoom.setPrice(hibernateRoom.getPrice());
                // Don't set collections (bookings, customersWhoPrefer)
                
                simpleRooms.add(simpleRoom);
            }
            
            return simpleRooms;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<RoomTbl> getRoomsByCategory(String category) throws RemoteException {
        try {
            if (category == null || category.trim().isEmpty()) {
                System.out.println("Category cannot be empty");
                return null;
            }
            
            List<RoomTbl> hibernateRooms = roomDao.findRoomsByCategory(category.trim());
            
            if (hibernateRooms == null) {
                return null;
            }
            
            // Convert to simple room objects
            List<RoomTbl> simpleRooms = new ArrayList<>();
            for (RoomTbl hibernateRoom : hibernateRooms) {
                RoomTbl simpleRoom = new RoomTbl();
                simpleRoom.setrNum(hibernateRoom.getrNum());
                simpleRoom.setrName(hibernateRoom.getrName());
                simpleRoom.setrType(hibernateRoom.getrType());
                simpleRoom.setrStatus(hibernateRoom.getrStatus());
                simpleRoom.setPrice(hibernateRoom.getPrice());
                
                simpleRooms.add(simpleRoom);
            }
            
            return simpleRooms;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<RoomTbl> getRoomsByStatus(String status) throws RemoteException {
        try {
            if (status == null || status.trim().isEmpty()) {
                System.out.println("Status cannot be empty");
                return null;
            }
            
            List<RoomTbl> hibernateRooms = roomDao.findRoomsByStatus(status.trim());
            
            if (hibernateRooms == null) {
                return null;
            }
            
            // Convert to simple room objects
            List<RoomTbl> simpleRooms = new ArrayList<>();
            for (RoomTbl hibernateRoom : hibernateRooms) {
                RoomTbl simpleRoom = new RoomTbl();
                simpleRoom.setrNum(hibernateRoom.getrNum());
                simpleRoom.setrName(hibernateRoom.getrName());
                simpleRoom.setrType(hibernateRoom.getrType());
                simpleRoom.setrStatus(hibernateRoom.getrStatus());
                simpleRoom.setPrice(hibernateRoom.getPrice());
                
                simpleRooms.add(simpleRoom);
            }
            
            return simpleRooms;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<RoomTbl> getAvailableRooms() throws RemoteException {
        try {
            List<RoomTbl> hibernateRooms = roomDao.findAvailableRooms();
            
            if (hibernateRooms == null) {
                return null;
            }
            
            // Convert to simple room objects
            List<RoomTbl> simpleRooms = new ArrayList<>();
            for (RoomTbl hibernateRoom : hibernateRooms) {
                RoomTbl simpleRoom = new RoomTbl();
                simpleRoom.setrNum(hibernateRoom.getrNum());
                simpleRoom.setrName(hibernateRoom.getrName());
                simpleRoom.setrType(hibernateRoom.getrType());
                simpleRoom.setrStatus(hibernateRoom.getrStatus());
                simpleRoom.setPrice(hibernateRoom.getPrice());
                
                simpleRooms.add(simpleRoom);
            }
            
            return simpleRooms;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public List<RoomTbl> getRoomsByPriceRange(int minPrice, int maxPrice) throws RemoteException {
        try {
            if (minPrice < 0 || maxPrice < 0) {
                System.out.println("Prices cannot be negative");
                return null;
            }
            
            if (minPrice > maxPrice) {
                System.out.println("Minimum price cannot be greater than maximum price");
                return null;
            }
            
            List<RoomTbl> hibernateRooms = roomDao.findRoomsByPriceRange(minPrice, maxPrice);
            
            if (hibernateRooms == null) {
                return null;
            }
            
            // Convert to simple room objects
            List<RoomTbl> simpleRooms = new ArrayList<>();
            for (RoomTbl hibernateRoom : hibernateRooms) {
                RoomTbl simpleRoom = new RoomTbl();
                simpleRoom.setrNum(hibernateRoom.getrNum());
                simpleRoom.setrName(hibernateRoom.getrName());
                simpleRoom.setrType(hibernateRoom.getrType());
                simpleRoom.setrStatus(hibernateRoom.getrStatus());
                simpleRoom.setPrice(hibernateRoom.getPrice());
                
                simpleRooms.add(simpleRoom);
            }
            
            return simpleRooms;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean updateRoomStatus(int roomId, String newStatus) throws RemoteException {
        try {
            if (newStatus == null || newStatus.trim().isEmpty()) {
                System.out.println("Status cannot be empty");
                return false;
            }
            
            // Validate status value
            String status = newStatus.trim();
            if (!isValidStatus(status)) {
                System.out.println("Invalid status. Valid statuses: Available, Occupied, Maintenance, Reserved");
                return false;
            }
            
            // Check if room exists
            if (!roomDao.roomNumberExists(roomId)) {
                System.out.println("Room does not exist");
                return false;
            }
            
            int result = roomDao.updateRoomStatus(roomId, status);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean isRoomExists(int roomId) throws RemoteException {
        try {
            return roomDao.roomNumberExists(roomId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean validateRoom(RoomTbl room) throws RemoteException {
        if (room == null) {
            System.out.println("Room cannot be null");
            return false;
        }
        
        if (room.getrName() == null || room.getrName().trim().isEmpty()) {
            System.out.println("Room name cannot be empty");
            return false;
        }
        
        if (room.getrType() == null || room.getrType().trim().isEmpty()) {
            System.out.println("Room type cannot be empty");
            return false;
        }
        
        // Validate room type
        String type = room.getrType().trim();
        if (!isValidRoomType(type)) {
            System.out.println("Invalid room type. Valid types: Single, Double, Suite, Deluxe, VIP");
            return false;
        }
        
        if (room.getrStatus() == null || room.getrStatus().trim().isEmpty()) {
            System.out.println("Room status cannot be empty");
            return false;
        }
        
        // Validate status
        if (!isValidStatus(room.getrStatus().trim())) {
            System.out.println("Invalid status. Valid statuses: Available, Occupied, Maintenance, Reserved");
            return false;
        }
        
        if (room.getPrice() < 0) {
            System.out.println("Room price cannot be negative");
            return false;
        }
        
        return true;
    }
    
    @Override
    public int getTotalRoomsCount() throws RemoteException {
        try {
            List<RoomTbl> rooms = getAllRooms(); // Use our fixed method
            return rooms != null ? rooms.size() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    @Override
    public int getRoomsCountByStatus(String status) throws RemoteException {
        try {
            if (status == null || status.trim().isEmpty()) {
                return 0;
            }
            
            List<RoomTbl> rooms = getRoomsByStatus(status.trim()); // Use our fixed method
            return rooms != null ? rooms.size() : 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    // Helper methods for validation
    private boolean isValidRoomType(String type) {
        String[] validTypes = {"Single", "Double", "Suite", "Deluxe", "VIP"};
        for (String validType : validTypes) {
            if (validType.equalsIgnoreCase(type)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isValidStatus(String status) {
        String[] validStatuses = {"Available", "Occupied", "Maintenance", "Reserved"};
        for (String validStatus : validStatuses) {
            if (validStatus.equalsIgnoreCase(status)) {
                return true;
            }
        }
        return false;
    }
    
    // Cleanup method to close DAO resources
    public void cleanup() {
        if (roomDao != null) {
            roomDao.closeSessionFactory();
        }
    }

    @Override
    public List<RoomTbl> getCustomerPreferredRooms(int customerId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean addRoomPreference(int customerId, int roomId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public boolean removeRoomPreference(int customerId, int roomId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public List<Customer> getCustomersWhoPreferRoom(int roomId) throws RemoteException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}