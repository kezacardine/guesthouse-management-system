package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Room;

/**
 *
 * @author Hp
 */
public interface RoomService extends Remote{
    Room recordRoom(Room roomObj) throws RemoteException;
    Room updateRoom(Room roomObj) throws RemoteException;
    Room deleteRoom(Room roomObj) throws RemoteException;
    Room findRoombyName(Room roomObj) throws RemoteException;
    List<Room> allRooms() throws RemoteException;
    
}