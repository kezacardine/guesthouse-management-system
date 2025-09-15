/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "signup")
public class Signup implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "signup_id")
    private int signupId;
    
    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;
    
    @Column(name = "password", nullable = false, length = 255)
    private String password;
    
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    // One-to-One relationship with Customer
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", unique = true)
    private Customer customer;
    
    // Default constructor
    public Signup() {}
    
    // Constructor with parameters
    public Signup(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }
    
    // Constructor with customer
    public Signup(String email, String password, String name, Customer customer) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.customer = customer;
    }
    
    // Getters and Setters
    public int getSignupId() {
        return signupId;
    }
    
    public void setSignupId(int signupId) {
        this.signupId = signupId;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Customer getCustomer() {
        return customer;
    }
    
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    @Override
    public String toString() {
        return "Signup{" +
                "signupId=" + signupId +
                ", email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", customer=" + customer +
                '}';
    }
}