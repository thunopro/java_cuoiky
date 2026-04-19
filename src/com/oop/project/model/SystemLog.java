package model;

import java.sql.Timestamp; // Nhớ import thư viện này cho cột thời gian

public class SystemLog {

    private int logId;        
    private String username;  
    private String action;       
    private Timestamp timestamp; 
    private String details;     

    public SystemLog() {
    }

    public SystemLog(String username, String action, String details) {
        this.username = username;
        this.action = action;
        this.details = details;
    }

    public SystemLog(int logId, String username, String action, Timestamp timestamp, String details) {
        this.logId = logId;
        this.username = username;
        this.action = action;
        this.timestamp = timestamp;
        this.details = details;
    }

    public int getLogId() {
        return logId;
    }

    public void setLogId(int logId) {
        this.logId = logId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    @Override
    public String toString() {
        return "SystemLog{" +
                "logId=" + logId +
                ", username='" + username + '\'' +
                ", action='" + action + '\'' +
                ", timestamp=" + timestamp +
                ", details='" + details + '\'' +
                '}';
    }
}