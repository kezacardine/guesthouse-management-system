/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.RoomDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;
import model.Room;
import service.RoomService;

/**
 *
 * @author Hp
 */
public class RoomServiceImpl extends UnicastRemoteObject implements RoomService{
    
    public RoomServiceImpl() throws RemoteException{}
    
    RoomDao dao = new RoomDao();
    @Override
    public Room recordRoom(Room roomObj) throws RemoteException {
       return dao.registerRoom(roomObj);
    }

    @Override
    public Room updateRoom(Room roomObj) throws RemoteException {
        return dao.updateRoom(roomObj);
    }

    @Override
    public Room deleteRoom(Room roomObj) throws RemoteException {
        return dao.deleteRoom(roomObj);
    }

    @Override
    public Room findRoombyName(Room roomObj) throws RemoteException {
        return dao.findRoomById(roomObj);
    }

    @Override
    public List<Room> allRooms() throws RemoteException {
        return dao.allcourses();
    }
    
    
}
