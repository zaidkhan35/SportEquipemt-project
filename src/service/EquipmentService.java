package service;

import database.DatabaseManager;
import model.*;
import java.time.LocalDate;
import java.util.List;

// ─── EquipmentService ─────────────────────────────────────────────────────────
public class EquipmentService {
    private final DatabaseManager db = DatabaseManager.getInstance();

    public List<Equipment> getAllEquipment() throws Exception {
        return db.getAllEquipment();
    }

    public List<Equipment> search(String keyword, String category) throws Exception {
        return db.searchEquipment(keyword, category);
    }

    public void addEquipment(String name, String category, int qty,
                             String condition, double finePerDay) throws Exception {
        if (name.isBlank()) throw new Exception("Equipment name is required.");
        if (qty <= 0)       throw new Exception("Quantity must be greater than 0.");
        String id = "E" + db.generateId("");
        Equipment e = new Equipment(id, name, category, qty, condition);
        e.setFinePerDay(finePerDay);
        db.addEquipment(e);
        db.logAction(AuthService.getCurrentUser().getUserId(),
                     "ADD_EQUIPMENT", id, "Added " + name);
    }

    public void updateEquipment(Equipment e) throws Exception {
        db.updateEquipment(e);
        db.logAction(AuthService.getCurrentUser().getUserId(),
                     "UPDATE_EQUIPMENT", e.getEquipmentId(), "Updated " + e.getName());
    }

    public Equipment getById(String id) throws Exception {
        return db.getEquipmentById(id);
    }
}
