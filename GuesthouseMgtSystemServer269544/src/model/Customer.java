/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "customer")
public class Customer implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private int custNum;
    
    @Column(name = "customer_name", nullable = false, length = 100)
    private String custName;
    
    @Column(name = "customer_phone", length = 20)
    private String custPhone;
    
    @Column(name = "customer_gender", length = 10)
    private String custGen;
    
    @Column(name = "customer_address", length = 255)
    private String custAdd;
    
    @Column(name = "customer_dob")
    @Temporal(TemporalType.DATE)
    private Date custDob;
    
    // One-to-Many relationship with Booking
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Booking> bookings;
    
    // One-to-One relationship with Signup
    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Signup signup;
    
    // Many-to-Many relationship with RoomTbl (for favorite rooms or room preferences)
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "customer_room_preferences",
        joinColumns = @JoinColumn(name = "customer_id"),
        inverseJoinColumns = @JoinColumn(name = "room_id")
    )
    private Set<RoomTbl> preferredRooms = new HashSet<>();
    
    // Default constructor
    public Customer() {}
    
    // Constructor with parameters
    public Customer(String custName, String custPhone, String custGen, String custAdd, Date custDob) {
        this.custName = custName;
        this.custPhone = custPhone;
        this.custGen = custGen;
        this.custAdd = custAdd;
        this.custDob = custDob;
    }
    
    // Getters and Setters
    public int getCustNum() {
        return custNum;
    }
    
    public void setCustNum(int custNum) {
        this.custNum = custNum;
    }
    
    public String getCustName() {
        return custName;
    }
    
    public void setCustName(String custName) {
        this.custName = custName;
    }
    
    public String getCustPhone() {
        return custPhone;
    }
    
    public void setCustPhone(String custPhone) {
        this.custPhone = custPhone;
    }
    
    public String getCustGen() {
        return custGen;
    }
    
    public void setCustGen(String custGen) {
        this.custGen = custGen;
    }
    
    public String getCustAdd() {
        return custAdd;
    }
    
    public void setCustAdd(String custAdd) {
        this.custAdd = custAdd;
    }
    
    public Date getCustDob() {
        return custDob;
    }
    
    public void setCustDob(Date custDob) {
        this.custDob = custDob;
    }
    
    public List<Booking> getBookings() {
        return bookings;
    }
    
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }
    
    public Signup getSignup() {
        return signup;
    }
    
    public void setSignup(Signup signup) {
        this.signup = signup;
    }
    
    public Set<RoomTbl> getPreferredRooms() {
        return preferredRooms;
    }
    
    public void setPreferredRooms(Set<RoomTbl> preferredRooms) {
        this.preferredRooms = preferredRooms;
    }
    
  @Override
public String toString() {
    return custName + " (ID: " + custNum + ")";
}
}