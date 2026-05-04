package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// ─── Issuance ─────────────────────────────────────────────────────────────────
public class Issuance {
    private String issuanceId;
    private String requestId;
    private String equipmentId;
    private String userId;
    private int quantityIssued;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String conditionOnReturn;
    private String staffId;

    public Issuance(String issuanceId, String requestId, String equipmentId,
                    String userId, int qty, LocalDate issueDate, LocalDate dueDate, String staffId) {
        this.issuanceId    = issuanceId;
        this.requestId     = requestId;
        this.equipmentId   = equipmentId;
        this.userId        = userId;
        this.quantityIssued= qty;
        this.issueDate     = issueDate;
        this.dueDate       = dueDate;
        this.staffId       = staffId;
    }

    public void recordReturn() { this.returnDate = LocalDate.now(); }
    public boolean isOverdue() {
        if (returnDate != null) return returnDate.isAfter(dueDate);
        return LocalDate.now().isAfter(dueDate);
    }
    public long getOverdueDays() {
        LocalDate end = returnDate != null ? returnDate : LocalDate.now();
        return isOverdue() ? ChronoUnit.DAYS.between(dueDate, end) : 0;
    }

    // Getters & Setters
    public String getIssuanceId()        { return issuanceId; }
    public String getRequestId()         { return requestId; }
    public String getEquipmentId()       { return equipmentId; }
    public String getUserId()            { return userId; }
    public int getQuantityIssued()       { return quantityIssued; }
    public LocalDate getIssueDate()      { return issueDate; }
    public LocalDate getDueDate()        { return dueDate; }
    public LocalDate getReturnDate()     { return returnDate; }
    public String getConditionOnReturn() { return conditionOnReturn; }
    public String getStaffId()           { return staffId; }
    public void setReturnDate(LocalDate d)         { this.returnDate = d; }
    public void setConditionOnReturn(String c)     { this.conditionOnReturn = c; }
}
