package service;

import database.DatabaseManager;
import model.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class RequestService {
    private final DatabaseManager db = DatabaseManager.getInstance();

    // UC-02: Submit Request
    public void submitRequest(String equipmentId, int qty,
                              LocalDate from, LocalDate till, String purpose) throws Exception {
        User u = AuthService.getCurrentUser();
        if (u == null) throw new Exception("Not logged in.");
        if (qty <= 0)  throw new Exception("Quantity must be at least 1.");
        if (from == null || till == null) throw new Exception("Please select dates.");
        if (till.isBefore(from))  throw new Exception("Return date must be after borrow date.");
        if (from.isBefore(LocalDate.now())) throw new Exception("Borrow date cannot be in the past.");

        Equipment e = db.getEquipmentById(equipmentId);
        if (e == null) throw new Exception("Equipment not found.");
        if (e.getAvailableQty() < qty)
            throw new Exception("Only " + e.getAvailableQty() + " units available.");

        String reqId = "REQ" + db.generateId("");
        Request r = new Request(reqId, u.getUserId(), equipmentId, qty, from, till, purpose);
        db.saveRequest(r);
        db.logAction(u.getUserId(), "SUBMIT_REQUEST", reqId,
                     "Requested " + qty + "x " + e.getName());

        // Notify SportsHead
        Notification n = new Notification("N" + db.generateId(""),
            "admin001", "New request from " + u.getName() + " for " + e.getName(), "REQUEST");
        db.saveNotification(n);
    }

    // UC-03: Approve Request
    public void approveRequest(String requestId) throws Exception {
        db.updateRequestStatus(requestId, "APPROVED", null);
        db.logAction(AuthService.getCurrentUser().getUserId(),
                     "APPROVE", requestId, "Request approved.");
        Request req = db.getRequestById(requestId);
        if (req != null) {
            Equipment e = db.getEquipmentById(req.getEquipmentId());
            String eqName = e != null ? e.getName() : req.getEquipmentId();
            Notification n = new Notification("N" + db.generateId(""),
                req.getUserId(), "Your request for " + eqName + " has been APPROVED!", "APPROVAL");
            db.saveNotification(n);
        }
    }

    // UC-03: Reject Request
    public void rejectRequest(String requestId, String reason) throws Exception {
        if (reason == null || reason.isBlank()) throw new Exception("Please provide a rejection reason.");
        db.updateRequestStatus(requestId, "REJECTED", reason);
        db.logAction(AuthService.getCurrentUser().getUserId(),
                     "REJECT", requestId, "Rejected: " + reason);
        Request req = db.getRequestById(requestId);
        if (req != null) {
            Equipment e = db.getEquipmentById(req.getEquipmentId());
            String eqName = e != null ? e.getName() : req.getEquipmentId();
            Notification n = new Notification("N" + db.generateId(""),
                req.getUserId(), "Your request for " + eqName + " was REJECTED. Reason: " + reason, "REJECTION");
            db.saveNotification(n);
        }
    }

    // UC-04: Issue Equipment
    public void issueEquipment(String requestId) throws Exception {
        Request req = db.getRequestById(requestId);
        if (req == null) throw new Exception("Request not found.");
        if (!"APPROVED".equals(req.getStatus())) throw new Exception("Request is not approved yet.");

        String issuanceId = "ISS" + db.generateId("");
        String userId     = req.getUserId();
        String equipId    = req.getEquipmentId();
        int    qty        = req.getQuantity();
        LocalDate from    = req.getRequiredFrom();
        LocalDate till    = req.getRequiredTill();
        String staffId    = AuthService.getCurrentUser().getUserId();

        Issuance iss = new Issuance(issuanceId, requestId, equipId,
                                    userId, qty, from, till, staffId);
        db.saveIssuance(iss);
        db.updateRequestStatus(requestId, "ISSUED", null);

        // Decrease inventory
        Equipment e = db.getEquipmentById(equipId);
        e.setAvailableQty(e.getAvailableQty() - qty);
        if (e.getAvailableQty() == 0) e.setStatus("BORROWED");
        db.updateEquipment(e);

        db.logAction(staffId, "ISSUE", issuanceId, "Issued " + qty + "x " + e.getName());
    }

    // UC-05: Return Equipment
    public void returnEquipment(String issuanceId, String condition, boolean damaged,
                                double damageAmount) throws Exception {
        String today = LocalDate.now().toString();
        db.recordReturn(issuanceId, today, condition);

        // Get issuance details
        List<String[]> active = db.getActiveIssuances(); // still fetches all
        // Fine calculation via FineService
        FineService fs = new FineService();
        fs.calculateAndSaveFine(issuanceId, damaged, damageAmount);

        db.logAction(AuthService.getCurrentUser().getUserId(),
                     "RETURN", issuanceId, "Equipment returned in condition: " + condition);
    }

    // Get requests
    public List<String[]> getPendingRequests() throws Exception {
        return db.getRequestsWithDetails("PENDING");
    }

    public List<String[]> getAllRequests() throws Exception {
        return db.getRequestsWithDetails("");
    }

    public List<String[]> getMyRequests() throws Exception {
        return db.getRequestsByUser(AuthService.getCurrentUser().getUserId());
    }

    public List<String[]> getActiveIssuances() throws Exception {
        return db.getActiveIssuances();
    }
}
