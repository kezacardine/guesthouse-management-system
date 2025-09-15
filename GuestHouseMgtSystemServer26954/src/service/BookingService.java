package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Booking;

/**
 *
 * @author Hp
 */
public interface BookingService extends Remote{
    Booking recordBooking(Booking bookingObj) throws RemoteException;
    Booking updateBooking(Booking bookingObj) throws RemoteException;
    Booking deleteBooking(Booking bookingObj) throws RemoteException;
    Booking findBookingbyName(Booking bookingObj) throws RemoteException;
    List<Booking> allBookings() throws RemoteException;
    
}