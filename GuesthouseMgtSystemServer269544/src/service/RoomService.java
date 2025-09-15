package service;

import model.RoomTbl;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Customer;

/**
 * Service interface for Room operations
 * Defines business logic methods for room management
 * Extends Remote for RMI functionality
 */
public interface RoomService extends Remote {
    
    /**
     * Creates a new room
     * @param room The room object to create
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean createRoom(RoomTbl room) throws RemoteException;
    
    /**
     * Updates an existing room
     * @param room The room object with updated information
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean updateRoom(RoomTbl room) throws RemoteException;
    
    /**
     * Deletes a room by ID
     * @param roomId The ID of the room to delete
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean deleteRoom(int roomId) throws RemoteException;
    
    /**
     * Finds a room by ID
     * @param roomId The ID of the room to find
     * @return The room object if found, null otherwise
     * @throws RemoteException if RMI communication fails
     */
    RoomTbl findRoomById(int roomId) throws RemoteException;
    
    /**
     * Retrieves all rooms
     * @return List of all rooms
     * @throws RemoteException if RMI communication fails
     */
    List<RoomTbl> getAllRooms() throws RemoteException;
    
    /**
     * Finds rooms by category/type
     * @param category The room category to search for
     * @return List of rooms in the specified category
     * @throws RemoteException if RMI communication fails
     */
    List<RoomTbl> getRoomsByCategory(String category) throws RemoteException;
    
    /**
     * Finds rooms by status
     * @param status The room status to search for
     * @return List of rooms with the specified status
     * @throws RemoteException if RMI communication fails
     */
    List<RoomTbl> getRoomsByStatus(String status) throws RemoteException;
    
    /**
     * Finds available rooms
     * @return List of available rooms
     * @throws RemoteException if RMI communication fails
     */
    List<RoomTbl> getAvailableRooms() throws RemoteException;
    
    /**
     * Finds rooms within a price range
     * @param minPrice Minimum price
     * @param maxPrice Maximum price
     * @return List of rooms within the price range
     * @throws RemoteException if RMI communication fails
     */
    List<RoomTbl> getRoomsByPriceRange(int minPrice, int maxPrice) throws RemoteException;
    
    /**
     * Updates room status
     * @param roomId The room ID
     * @param newStatus The new status
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean updateRoomStatus(int roomId, String newStatus) throws RemoteException;
    
    /**
     * Checks if a room ID exists
     * @param roomId The room ID to check
     * @return true if exists, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean isRoomExists(int roomId) throws RemoteException;
    
    /**
     * Validates room data before creating/updating
     * @param room The room to validate
     * @return true if valid, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean validateRoom(RoomTbl room) throws RemoteException;
    
    /**
     * Gets total number of rooms
     * @return Total number of rooms
     * @throws RemoteException if RMI communication fails
     */
    int getTotalRoomsCount() throws RemoteException;
    
    /**
     * Gets count of rooms by status
     * @param status The status to count
     * @return Number of rooms with the specified status
     * @throws RemoteException if RMI communication fails
     */
    int getRoomsCountByStatus(String status) throws RemoteException;
    
    List<RoomTbl> getCustomerPreferredRooms(int customerId) throws RemoteException;
boolean addRoomPreference(int customerId, int roomId) throws RemoteException;
boolean removeRoomPreference(int customerId, int roomId) throws RemoteException;
List<Customer> getCustomersWhoPreferRoom(int roomId) throws RemoteException;
}