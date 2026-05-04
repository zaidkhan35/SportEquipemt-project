package model;

import java.time.LocalDate;

public class Request {
    private String requestId;
    private String userId;
    private String equipmentId;
    private int quantity;
    private LocalDate requestDate;
    private LocalDate requiredFrom;
    private LocalDate requiredTill;
    private String status;           // PENDING, APPROVED, REJECTED, ISSUED, RETURNED
    private String rejectionReason;
    private String purpose;

    public Request(String requestId, String userId, String equipmentId,
                   int quantity, LocalDate requiredFrom, LocalDate requiredTill, String purpose) {
        this.requestId    = requestId;
        this.userId       = userId;
        this.equipmentId  = equipmentId;
        this.quantity     = quantity;
        this.requestDate  = LocalDate.now();
        this.requiredFrom = requiredFrom;
        this.requiredTill = requiredTill;
        this.status       = "PENDING";
        this.purpose      = purpose;
    }

    public void submit()  { this.status = "PENDING"; }
    public void cancel()  { this.status = "CANCELLED"; }

    // Getters
    public String getRequestId()      { return requestId; }
    public String getUserId()         { return userId; }
    public String getEquipmentId()    { return equipmentId; }
    public int getQuantity()          { return quantity; }
    public LocalDate getRequestDate() { return requestDate; }
    public LocalDate getRequiredFrom(){ return requiredFrom; }
    public LocalDate getRequiredTill(){ return requiredTill; }
    public String getStatus()         { return status; }
    public String getRejectionReason(){ return rejectionReason; }
    public String getPurpose()        { return purpose; }

    // Setters
    public void setStatus(String s)           { this.status = s; }
    public void setRejectionReason(String r)  { this.rejectionReason = r; }
}
