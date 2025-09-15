/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;
import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "booking")
public class Booking implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id")
    private int RNum;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private RoomTbl room;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
    
    @Column(name = "booking_date", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date Bdate;
    
    @Column(name = "duration", nullable = false)
    private int Duration;
    
    @Column(name = "cost", nullable = false)
    private int Cost;
    
    // Default constructor
    public Booking() {}
    
    // Constructor with parameters
    public Booking(RoomTbl room, Customer customer, Date bdate, int duration, int cost) {
        this.room = room;
        this.customer = customer;
        this.Bdate = bdate;
        this.Duration = duration;
        this.Cost = cost;
    }
    
    // Getters and Setters
    public int getRNum() {
        return RNum;
    }
    
    public void setRNum(int rNum) {
        RNum = rNum;
    }
    
    public RoomTbl getRoom() {
        return room;
    }
    
    public void setRoom(RoomTbl room) {
        this.room = room;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    public Date getBdate() {
        return Bdate;
    }
    
    public void setBdate(Date bdate) {
        Bdate = bdate;
    }
    
    public int getDuration() {
        return Duration;
    }
    
    public void setDuration(int duration) {
        Duration = duration;
    }
    
    public int getCost() {
        return Cost;
    }
    
    public void setCost(int cost) {
        Cost = cost;
    }
    
    @Override
    public String toString() {
        return "Booking{" +
                "RNum=" + RNum +
                ", room=" + room +
                ", customer=" + customer +
                ", Bdate=" + Bdate +
                ", Duration=" + Duration +
                ", Cost=" + Cost +
                '}';
    }
}