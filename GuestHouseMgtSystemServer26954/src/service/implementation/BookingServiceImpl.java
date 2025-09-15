/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.BookingDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Booking;
import service.BookingService;

/**
 *
 * @author Hp
 */
public class BookingServiceImpl extends UnicastRemoteObject implements BookingService{
    
    public BookingServiceImpl() throws RemoteException{}
    
    BookingDao dao = new BookingDao();
    @Override
    public Booking recordBooking(Booking bookingObj) throws RemoteException {
       return dao.registerBooking(bookingObj);
    }

    @Override
    public Booking updateBooking(Booking bookingObj) throws RemoteException {
        return dao.updateBooking(bookingObj);
    }

    @Override
    public Booking deleteBooking(Booking bookingObj) throws RemoteException {
        return dao.deleteBooking(bookingObj);
    }

    @Override
    public Booking findBookingbyName(Booking bookingObj) throws RemoteException {
        return dao.findBookingById(bookingObj);
    }

    @Override
    public List<Booking> allBookings() throws RemoteException {
        return dao.allcourses();
    }
    
    
}
