/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import service.implementation.*;


/**
 *
 * @author Hp
 */
public class Server {
     public static void main(String[] args) {
        try {
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");
            Registry theRegistry = LocateRegistry.createRegistry(6000);
            theRegistry.rebind("customer", new CustomerServiceImpl());
            theRegistry.rebind("booking", new BookingServiceImpl());
            theRegistry.rebind("room", new RoomServiceImpl());
            theRegistry.rebind("user", new UserServiceImpl());
            theRegistry.rebind("employee", new EmployeeServiceImpl());
            System.out.println("server is running on port 6000");
            Thread.currentThread().join();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
