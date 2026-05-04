package service;

import database.DatabaseManager;
import model.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class FineService {
    private final DatabaseManager db = DatabaseManager.getInstance();

    public double calculateAndSaveFine(String issuanceId, boolean damaged,
                                        double damageAmount) throws Exception {
        Issuance iss = db.getIssuanceById(issuanceId);
        if (iss == null) return 0;

        String userId  = iss.getUserId();
        String equipId = iss.getEquipmentId();
        LocalDate dueDate    = iss.getDueDate();
        LocalDate returnDate = LocalDate.now();
        int qty = iss.getQuantityIssued();

        Equipment e = db.getEquipmentById(equipId);
        double total = 0;

        // Overdue fine
        if (returnDate.isAfter(dueDate)) {
            long days = ChronoUnit.DAYS.between(dueDate, returnDate);
            double overdueFine = days * (e != null ? e.getFinePerDay() : 50.0) * qty;
            total += overdueFine;
            Fine f = new Fine(db.generateId("F"), issuanceId, userId, overdueFine, "OVERDUE");
            db.saveFine(f);
            Notification n = new Notification(db.generateId("N"), userId,
                "Overdue fine of PKR " + String.format("%.2f", overdueFine) +
                " applied. " + days + " day(s) late.", "FINE");
            db.saveNotification(n);
        }

        // Damage fine
        if (damaged && damageAmount > 0) {
            total += damageAmount;
            Fine f = new Fine(db.generateId("F"), issuanceId, userId, damageAmount, "DAMAGE");
            db.saveFine(f);
            Notification n = new Notification(db.generateId("N"), userId,
                "Damage fine of PKR " + String.format("%.2f", damageAmount) + " applied.", "FINE");
            db.saveNotification(n);
        }

        // Restore inventory
        if (e != null) {
            e.setAvailableQty(e.getAvailableQty() + qty);
            if (e.getAvailableQty() > 0) e.setStatus("AVAILABLE");
            db.updateEquipment(e);
        }

        return total;
    }

    public List<String[]> getAllFines() throws Exception {
        return db.getAllFines();
    }

    public List<String[]> getMyFines() throws Exception {
        return db.getFinesByUser(AuthService.getCurrentUser().getUserId());
    }
}
