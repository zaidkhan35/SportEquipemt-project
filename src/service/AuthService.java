package service;

import database.DatabaseManager;
import model.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

// ─── AuthService ──────────────────────────────────────────────────────────────
public class AuthService {
    private final DatabaseManager db = DatabaseManager.getInstance();
    private static User currentUser;

    public User login(String email, String password) throws Exception {
        if (email.isBlank() || password.isBlank())
            throw new Exception("Email and password cannot be empty.");
        User u = db.authenticate(email, password);
        if (u == null) throw new Exception("Invalid credentials. Please try again.");
        currentUser = u;
        db.logAction(u.getUserId(), "LOGIN", "System", u.getName() + " logged in.");
        return u;
    }

    public void register(String name, String email, String password,
                         String role, String extra) throws Exception {
        if (name.isBlank() || email.isBlank() || password.isBlank())
            throw new Exception("All fields are required.");
        if (password.length() < 6)
            throw new Exception("Password must be at least 6 characters.");
        String id = role.charAt(0) + db.generateId("");
        db.registerUser(id, name, email, password, role, extra);
    }

    public static User getCurrentUser() { return currentUser; }
    public static void logout()         { currentUser = null; }
}
