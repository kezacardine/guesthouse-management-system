/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author Hp
 */
public class UserSession implements Serializable{
   
        private String sessionId;
    private String userId;
    private String userEmail;
    private String userName;
    private Date creationTime;
    private Date lastAccessTime;
    private Map<String, Object> sessionData;
    private boolean isActive;
    private String loginMethod; // "traditional" or "otp"
    
    public UserSession(String sessionId, Signup user, String loginMethod) {
        this.sessionId = sessionId;
        this.userId = String.valueOf(user.getSignupId());
        this.userEmail = user.getEmail();
        this.userName = user.getName();
        this.creationTime = new Date();
        this.lastAccessTime = new Date();
        this.sessionData = new HashMap<>();
        this.isActive = true;
        this.loginMethod = loginMethod;
    }
    
    // Getters and setters
    public String getSessionId() { return sessionId; }
    public String getUserId() { return userId; }
    public String getUserEmail() { return userEmail; }
    public String getUserName() { return userName; }
    public Date getCreationTime() { return creationTime; }
    public Date getLastAccessTime() { return lastAccessTime; }
    public String getLoginMethod() { return loginMethod; }
    
    public void updateLastAccessTime() { 
        this.lastAccessTime = new Date(); 
    }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    
    public void setAttribute(String key, Object value) {
        sessionData.put(key, value);
    }
    
    public Object getAttribute(String key) {
        return sessionData.get(key);
    }
    
    public Map<String, Object> getAllAttributes() {
        return new HashMap<>(sessionData);
    }
    
    public boolean isExpired(long timeoutMinutes) {
        long timeSinceLastAccess = new Date().getTime() - lastAccessTime.getTime();
        return timeSinceLastAccess > (timeoutMinutes * 60 * 1000);
    }
    
}
