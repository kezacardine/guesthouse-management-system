/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
/**
 *
 * @author Hp
 */
@Entity
@Table(name = "email_otp")
public class EmailOTP implements Serializable{
  @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "otp_id")
    private int otpId;
    
    @Column(name = "email", nullable = false, length = 100)
    private String email;
    
    @Column(name = "otp_code", nullable = false, length = 6)
    private String otpCode;
    
    @Column(name = "purpose", nullable = false, length = 50)
    private String purpose; // LOGIN, REGISTRATION, PASSWORD_RESET
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;
    
    @Column(name = "attempts", nullable = false)
    private int attempts = 0;
    
    @Column(name = "max_attempts", nullable = false)
    private int maxAttempts = 3;
    
    @Column(name = "is_verified", nullable = false)
    private boolean isVerified = false;
    
    @Column(name = "is_active", nullable = false)
    private boolean isActive = true;
    
    // Default constructor
    public EmailOTP() {
        this.createdAt = LocalDateTime.now();
        this.expiresAt = LocalDateTime.now().plusMinutes(5); // 5 minutes expiry
    }
    
    // Constructor with parameters
    public EmailOTP(String email, String otpCode, String purpose) {
        this();
        this.email = email;
        this.otpCode = otpCode;
        this.purpose = purpose;
    }
    
    // Constructor with custom expiry
    public EmailOTP(String email, String otpCode, String purpose, int expiryMinutes) {
        this.email = email;
        this.otpCode = otpCode;
        this.purpose = purpose;
        this.createdAt = LocalDateTime.now();
        this.expiresAt = LocalDateTime.now().plusMinutes(expiryMinutes);
    }
    
    // Getters and Setters
    public int getOtpId() {
        return otpId;
    }
    
    public void setOtpId(int otpId) {
        this.otpId = otpId;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getOtpCode() {
        return otpCode;
    }
    
    public void setOtpCode(String otpCode) {
        this.otpCode = otpCode;
    }
    
    public String getPurpose() {
        return purpose;
    }
    
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
    
    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
    
    public int getAttempts() {
        return attempts;
    }
    
    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }
    
    public int getMaxAttempts() {
        return maxAttempts;
    }
    
    public void setMaxAttempts(int maxAttempts) {
        this.maxAttempts = maxAttempts;
    }
    
    public boolean isVerified() {
        return isVerified;
    }
    
    public void setVerified(boolean verified) {
        isVerified = verified;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    // Utility methods
    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expiresAt);
    }
    
    public boolean hasAttemptsLeft() {
        return attempts < maxAttempts;
    }
    
    public void incrementAttempts() {
        this.attempts++;
    }
    
    public long getSecondsUntilExpiry() {
        return java.time.Duration.between(LocalDateTime.now(), expiresAt).getSeconds();
    }
    
    @Override
    public String toString() {
        return "EmailOTP{" +
                "otpId=" + otpId +
                ", email='" + email + '\'' +
                ", purpose='" + purpose + '\'' +
                ", createdAt=" + createdAt +
                ", expiresAt=" + expiresAt +
                ", attempts=" + attempts +
                ", maxAttempts=" + maxAttempts +
                ", isVerified=" + isVerified +
                ", isActive=" + isActive +
                '}';
    }  
}
