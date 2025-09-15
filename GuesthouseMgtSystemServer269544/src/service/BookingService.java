package service;

import model.Booking;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Service interface for Booking operations
 * Defines business logic methods for booking management
 * Extends Remote for RMI functionality
 */
public interface BookingService extends Remote {
    
    /**
     * Creates a new booking
     * @param booking The booking object to create
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean createBooking(Booking booking) throws RemoteException;
    
    /**
     * Updates an existing booking
     * @param booking The booking object with updated information
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean updateBooking(Booking booking) throws RemoteException;
    
    /**
     * Deletes a booking by its ID
     * @param bookingId The ID of the booking to delete
     * @return true if successful, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean deleteBooking(int bookingId) throws RemoteException;
    
    /**
     * Finds a booking by its ID
     * @param bookingId The ID of the booking to find
     * @return The booking object if found, null otherwise
     * @throws RemoteException if RMI communication fails
     */
    Booking findBookingById(int bookingId) throws RemoteException;
    
    /**
     * Retrieves all bookings
     * @return List of all bookings
     * @throws RemoteException if RMI communication fails
     */
    List<Booking> getAllBookings() throws RemoteException;
    
    /**
     * Finds all bookings for a specific customer
     * @param customerId The customer ID
     * @return List of bookings for the customer
     * @throws RemoteException if RMI communication fails
     */
    List<Booking> getBookingsByCustomer(int customerId) throws RemoteException;
    
    /**
     * Finds all bookings for a specific room
     * @param roomId The room ID
     * @return List of bookings for the room
     * @throws RemoteException if RMI communication fails
     */
    List<Booking> getBookingsByRoom(int roomId) throws RemoteException;
    
    /**
     * Checks if a booking ID exists
     * @param bookingId The booking ID to check
     * @return true if exists, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean isBookingExists(int bookingId) throws RemoteException;
    
    /**
     * Calculates total revenue from all bookings
     * @return Total revenue amount
     * @throws RemoteException if RMI communication fails
     */
    double calculateTotalRevenue() throws RemoteException;
    
    /**
     * Validates booking data before creating/updating
     * @param booking The booking to validate
     * @return true if valid, false otherwise
     * @throws RemoteException if RMI communication fails
     */
    boolean validateBooking(Booking booking) throws RemoteException;
}