/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "room_tbl")
public class RoomTbl implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id")
    private int rNum;
    
    @Column(name = "room_name", nullable = false, length = 100)
    private String rName;
    
    @Column(name = "room_type", length = 50)
    private String rType;
    
    @Column(name = "room_status", length = 20)
    private String rStatus;
    
    @Column(name = "price", nullable = false)
    private int price;
    
    // One-to-Many relationship with Booking
    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Booking> bookings;
    
    // Many-to-Many relationship with Customer (for room preferences)
    @ManyToMany(mappedBy = "preferredRooms", fetch = FetchType.LAZY)
    private Set<Customer> customersWhoPrefer = new HashSet<>();
    
    // Default constructor
    public RoomTbl() {}
    
    // Constructor with parameters
    public RoomTbl(String rName, String rType, String rStatus, int price) {
        this.rName = rName;
        this.rType = rType;
        this.rStatus = rStatus;
        this.price = price;
    }
    
    // Getters and Setters
    public int getrNum() {
        return rNum;
    }
    
    public void setrNum(int rNum) {
        this.rNum = rNum;
    }
    
    public String getrName() {
        return rName;
    }
    
    public void setrName(String rName) {
        this.rName = rName;
    }
    
    public String getrType() {
        return rType;
    }
    
    public void setrType(String rType) {
        this.rType = rType;
    }
    
    public String getrStatus() {
        return rStatus;
    }
    
    public void setrStatus(String rStatus) {
        this.rStatus = rStatus;
    }
    
    public int getPrice() {
        return price;
    }
    
    public void setPrice(int price) {
        this.price = price;
    }
    
    public List<Booking> getBookings() {
        return bookings;
    }
    
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }
    
    public Set<Customer> getCustomersWhoPrefer() {
        return customersWhoPrefer;
    }
    
    public void setCustomersWhoPrefer(Set<Customer> customersWhoPrefer) {
        this.customersWhoPrefer = customersWhoPrefer;
    }
    
    @Override
public String toString() {
    return rName + " - " + rType + " (ID: " + rNum + ")";
}
}