package model;

import java.time.LocalDate;

public class MaintenanceSchedule {
    private String scheduleId;
    private String equipmentId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String notes;
    private String status;  // SCHEDULED, IN_PROGRESS, COMPLETED

    public MaintenanceSchedule(String scheduleId, String equipmentId,
                               LocalDate startDate, LocalDate endDate, String notes) {
        this.scheduleId  = scheduleId;
        this.equipmentId = equipmentId;
        this.startDate   = startDate;
        this.endDate     = endDate;
        this.notes       = notes;
        this.status      = "SCHEDULED";
    }

    public void markInProgress() { this.status = "IN_PROGRESS"; }
    public void complete()       { this.status = "COMPLETED"; }

    public String getScheduleId()  { return scheduleId; }
    public String getEquipmentId() { return equipmentId; }
    public LocalDate getStartDate(){ return startDate; }
    public LocalDate getEndDate()  { return endDate; }
    public String getNotes()       { return notes; }
    public String getStatus()      { return status; }
    public void setStatus(String s){ this.status = s; }
    public void setNotes(String n) { this.notes = n; }
}
