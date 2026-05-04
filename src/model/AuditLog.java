package model;

import java.time.LocalDateTime;

public class AuditLog
 {
    private String logId;
    private String userId;
    private String action;         
    private String targetEntity;   
    private String description;
    private LocalDateTime timestamp;

    public AuditLog(String logId, String userId, String action,
                    String targetEntity, String description) {
        this.logId        = logId;
        this.userId       = userId;
        this.action       = action;
        this.targetEntity = targetEntity;
        this.description  = description;
        this.timestamp    = LocalDateTime.now();
    }

    public void record() { /* persisted via DatabaseManager */ }

    public String getLogId()          { return logId; }
    public String getUserId()         { return userId; }
    public String getAction()         { return action; }
    public String getTargetEntity()   { return targetEntity; }
    public String getDescription()    { return description; }
    public LocalDateTime getTimestamp(){ return timestamp; }
}
