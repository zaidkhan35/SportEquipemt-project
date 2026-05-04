package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

// ─── Fine ─────────────────────────────────────────────────────────────────────
public class Fine {
    private String fineId;
    private String issuanceId;
    private String userId;
    private double amount;
    private String reason;   // OVERDUE, DAMAGE
    private String status;   // PENDING, PAID
    private LocalDate fineDate;

    public Fine(String fineId, String issuanceId, String userId,
                double amount, String reason) {
        this.fineId     = fineId;
        this.issuanceId = issuanceId;
        this.userId     = userId;
        this.amount     = amount;
        this.reason     = reason;
        this.status     = "PENDING";
        this.fineDate   = LocalDate.now();
    }

    public void markPaid() { this.status = "PAID"; }

    public String getFineId()     { return fineId; }
    public String getIssuanceId() { return issuanceId; }
    public String getUserId()     { return userId; }
    public double getAmount()     { return amount; }
    public String getReason()     { return reason; }
    public String getStatus()     { return status; }
    public LocalDate getFineDate(){ return fineDate; }
    public void setAmount(double a) { this.amount = a; }
    public void setStatus(String s) { this.status = s; }
}
