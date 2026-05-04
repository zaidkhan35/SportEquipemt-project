package model;

import java.time.LocalDateTime;

public class Notification {
    private String notificationId;
    private String userId;
    private String content;
    private LocalDateTime dateSent;
    private String type;   // OVERDUE, APPROVAL, REJECTION, FINE, MAINTENANCE
    private boolean isRead;

    public Notification(String notificationId, String userId, String content, String type) {
        this.notificationId = notificationId;
        this.userId         = userId;
        this.content        = content;
        this.type           = type;
        this.dateSent       = LocalDateTime.now();
        this.isRead         = false;
    }

    public void send()     { System.out.println("[NOTIFY " + userId + "]: " + content); }
    public void markRead() { this.isRead = true; }

    public String getNotificationId() { return notificationId; }
    public String getUserId()         { return userId; }
    public String getContent()        { return content; }
    public LocalDateTime getDateSent(){ return dateSent; }
    public String getType()           { return type; }
    public boolean isRead()           { return isRead; }
}
