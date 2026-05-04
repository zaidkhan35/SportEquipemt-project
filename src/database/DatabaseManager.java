package database;

import model.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Pure-Java in-memory data store with file persistence.
 * No external JDBC driver needed. Data saved to .dat files.
 */
public class DatabaseManager {

    private static DatabaseManager instance;
    private static final String DATA_DIR = "data/";

    // In-memory storage
    private final Map<String, User>                users       = new LinkedHashMap<>();
    private final Map<String, Equipment>           equipment   = new LinkedHashMap<>();
    private final Map<String, Request>             requests    = new LinkedHashMap<>();
    private final Map<String, Issuance>            issuances   = new LinkedHashMap<>();
    private final Map<String, Fine>                fines       = new LinkedHashMap<>();
    private final Map<String, Notification>        notifications = new LinkedHashMap<>();
    private final Map<String, MaintenanceSchedule> maintenance  = new LinkedHashMap<>();
    private final List<String[]>                   auditLog    = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(System.currentTimeMillis() % 100000);

    private DatabaseManager() {
        new File(DATA_DIR).mkdirs();
        loadFromDisk();
        if (users.isEmpty()) seedDefaultData();
    }

    public static DatabaseManager getInstance() {
        if (instance == null) instance = new DatabaseManager();
        return instance;
    }

    // ── ID generator ─────────────────────────────────────────────────────────
    public String generateId(String prefix) {
        return prefix + idCounter.incrementAndGet();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  SEED DATA
    // ══════════════════════════════════════════════════════════════════════════
    private void seedDefaultData() {
        // Default users
        SportsHead head = new SportsHead("admin001","Admin SportsHead","admin@fast.edu.pk","admin123");
        Student s1 = new Student("s001","Ali Khan","ali@fast.edu.pk","pass123");
        Student s2 = new Student("s002","Sara Ahmed","sara@fast.edu.pk","pass123");
        Teacher t1 = new Teacher("t001","Dr. Aslam","aslam@fast.edu.pk","pass123");
        users.put(head.getUserId(), head);
        users.put(s1.getUserId(), s1);
        users.put(s2.getUserId(), s2);
        users.put(t1.getUserId(), t1);

        // Default equipment
        String[][] eq = {
            {"E001","Cricket Bat","Cricket","10","GOOD"},
            {"E002","Football","Football","8","GOOD"},
            {"E003","Basketball","Basketball","6","FAIR"},
            {"E004","Badminton Racket","Badminton","12","GOOD"},
            {"E005","Volleyball","Volleyball","5","GOOD"},
            {"E006","Tennis Racket","Tennis","4","FAIR"},
            {"E007","Hockey Stick","Hockey","8","GOOD"},
            {"E008","Table Tennis Bat","Table Tennis","10","GOOD"},
        };
        for (String[] e : eq) {
            Equipment item = new Equipment(e[0], e[1], e[2], Integer.parseInt(e[3]), e[4]);
            equipment.put(item.getEquipmentId(), item);
        }
        saveToDisk();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  FILE PERSISTENCE (simple Properties-based CSV format)
    // ══════════════════════════════════════════════════════════════════════════
    private void saveToDisk() {
        try {
            saveUsers(); saveEquipment(); saveRequests();
            saveIssuances(); saveFines(); saveNotifications();
        } catch (IOException e) { System.err.println("Save error: " + e.getMessage()); }
    }

    private void loadFromDisk() {
        try {
            loadUsers(); loadEquipment(); loadRequests();
            loadIssuances(); loadFines(); loadNotifications();
        } catch (Exception e) { System.err.println("Load (fresh start): " + e.getMessage()); }
    }

    // — Users —
    private void saveUsers() throws IOException {
        PrintWriter pw = new PrintWriter(DATA_DIR + "users.csv");
        pw.println("userId,name,email,password,role");
        for (User u : users.values())
            pw.println(csv(u.getUserId(), u.getName(), u.getEmail(), u.getPassword(), u.getRole()));
        pw.close();
    }
    private void loadUsers() throws IOException {
        File f = new File(DATA_DIR + "users.csv");
        if (!f.exists()) return;
        BufferedReader br = new BufferedReader(new FileReader(f));
        br.readLine(); // header
        String line;
        while ((line = br.readLine()) != null) {
            String[] p = splitCsv(line);
            if (p.length < 5) continue;
            User u = switch (p[4]) {
                case "SPORTS_HEAD" -> new SportsHead(p[0], p[1], p[2], p[3]);
                case "TEACHER"     -> new Teacher(p[0], p[1], p[2], p[3]);
                default            -> new Student(p[0], p[1], p[2], p[3]);
            };
            users.put(u.getUserId(), u);
        }
        br.close();
    }

    // — Equipment —
    private void saveEquipment() throws IOException {
        PrintWriter pw = new PrintWriter(DATA_DIR + "equipment.csv");
        pw.println("id,name,category,qty,availQty,condition,status,finePerDay");
        for (Equipment e : equipment.values())
            pw.println(csv(e.getEquipmentId(), e.getName(), e.getCategory(),
                String.valueOf(e.getQuantity()), String.valueOf(e.getAvailableQty()),
                e.getCondition(), e.getStatus(), String.valueOf(e.getFinePerDay())));
        pw.close();
    }
    private void loadEquipment() throws IOException {
        File f = new File(DATA_DIR + "equipment.csv");
        if (!f.exists()) return;
        BufferedReader br = new BufferedReader(new FileReader(f));
        br.readLine();
        String line;
        while ((line = br.readLine()) != null) {
            String[] p = splitCsv(line);
            if (p.length < 8) continue;
            Equipment e = new Equipment(p[0], p[1], p[2], Integer.parseInt(p[3]), p[5]);
            e.setAvailableQty(Integer.parseInt(p[4]));
            e.setStatus(p[6]);
            e.setFinePerDay(Double.parseDouble(p[7]));
            equipment.put(e.getEquipmentId(), e);
        }
        br.close();
    }

    // — Requests —
    private void saveRequests() throws IOException {
        PrintWriter pw = new PrintWriter(DATA_DIR + "requests.csv");
        pw.println("requestId,userId,equipmentId,qty,requestDate,requiredFrom,requiredTill,status,purpose,rejectionReason");
        for (Request r : requests.values())
            pw.println(csv(r.getRequestId(), r.getUserId(), r.getEquipmentId(),
                String.valueOf(r.getQuantity()), r.getRequestDate().toString(),
                r.getRequiredFrom().toString(), r.getRequiredTill().toString(),
                r.getStatus(), r.getPurpose() != null ? r.getPurpose() : "",
                r.getRejectionReason() != null ? r.getRejectionReason() : ""));
        pw.close();
    }
    private void loadRequests() throws IOException {
        File f = new File(DATA_DIR + "requests.csv");
        if (!f.exists()) return;
        BufferedReader br = new BufferedReader(new FileReader(f));
        br.readLine();
        String line;
        while ((line = br.readLine()) != null) {
            String[] p = splitCsv(line);
            if (p.length < 10) continue;
            Request r = new Request(p[0], p[1], p[2], Integer.parseInt(p[3]),
                LocalDate.parse(p[5]), LocalDate.parse(p[6]), p[8]);
            r.setStatus(p[7]);
            if (!p[9].isEmpty()) r.setRejectionReason(p[9]);
            requests.put(r.getRequestId(), r);
        }
        br.close();
    }

    // — Issuances —
    private void saveIssuances() throws IOException {
        PrintWriter pw = new PrintWriter(DATA_DIR + "issuances.csv");
        pw.println("issuanceId,requestId,equipmentId,userId,qty,issueDate,dueDate,returnDate,condition,staffId");
        for (Issuance i : issuances.values())
            pw.println(csv(i.getIssuanceId(), i.getRequestId(), i.getEquipmentId(),
                i.getUserId(), String.valueOf(i.getQuantityIssued()),
                i.getIssueDate().toString(), i.getDueDate().toString(),
                i.getReturnDate() != null ? i.getReturnDate().toString() : "",
                i.getConditionOnReturn() != null ? i.getConditionOnReturn() : "",
                i.getStaffId() != null ? i.getStaffId() : ""));
        pw.close();
    }
    private void loadIssuances() throws IOException {
        File f = new File(DATA_DIR + "issuances.csv");
        if (!f.exists()) return;
        BufferedReader br = new BufferedReader(new FileReader(f));
        br.readLine();
        String line;
        while ((line = br.readLine()) != null) {
            String[] p = splitCsv(line);
            if (p.length < 10) continue;
            Issuance i = new Issuance(p[0], p[1], p[2], p[3], Integer.parseInt(p[4]),
                LocalDate.parse(p[5]), LocalDate.parse(p[6]), p[9]);
            if (!p[7].isEmpty()) i.setReturnDate(LocalDate.parse(p[7]));
            if (!p[8].isEmpty()) i.setConditionOnReturn(p[8]);
            issuances.put(i.getIssuanceId(), i);
        }
        br.close();
    }

    // — Fines —
    private void saveFines() throws IOException {
        PrintWriter pw = new PrintWriter(DATA_DIR + "fines.csv");
        pw.println("fineId,issuanceId,userId,amount,reason,status,fineDate");
        for (Fine f : fines.values())
            pw.println(csv(f.getFineId(), f.getIssuanceId(), f.getUserId(),
                String.valueOf(f.getAmount()), f.getReason(), f.getStatus(),
                f.getFineDate().toString()));
        pw.close();
    }
    private void loadFines() throws IOException {
        File f = new File(DATA_DIR + "fines.csv");
        if (!f.exists()) return;
        BufferedReader br = new BufferedReader(new FileReader(f));
        br.readLine();
        String line;
        while ((line = br.readLine()) != null) {
            String[] p = splitCsv(line);
            if (p.length < 7) continue;
            Fine fine = new Fine(p[0], p[1], p[2], Double.parseDouble(p[3]), p[4]);
            fine.setStatus(p[5]);
            fines.put(fine.getFineId(), fine);
        }
        br.close();
    }

    // — Notifications —
    private void saveNotifications() throws IOException {
        PrintWriter pw = new PrintWriter(DATA_DIR + "notifications.csv");
        pw.println("id,userId,content,type,dateSent,isRead");
        for (Notification n : notifications.values())
            pw.println(csv(n.getNotificationId(), n.getUserId(),
                n.getContent().replace(",","；"), // escape commas in content
                n.getType(), n.getDateSent().toString(),
                n.isRead() ? "1" : "0"));
        pw.close();
    }
    private void loadNotifications() throws IOException {
        File f = new File(DATA_DIR + "notifications.csv");
        if (!f.exists()) return;
        BufferedReader br = new BufferedReader(new FileReader(f));
        br.readLine();
        String line;
        while ((line = br.readLine()) != null) {
            String[] p = splitCsv(line);
            if (p.length < 6) continue;
            Notification n = new Notification(p[0], p[1], p[2].replace("；",","), p[3]);
            if ("1".equals(p[5])) n.markRead();
            notifications.put(n.getNotificationId(), n);
        }
        br.close();
    }

    // ── CSV helpers ───────────────────────────────────────────────────────────
    private String csv(String... parts) {
        return String.join(",", parts);
    }
    private String[] splitCsv(String line) {
        return line.split(",", -1);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  USER OPERATIONS
    // ══════════════════════════════════════════════════════════════════════════
    public User authenticate(String email, String password) {
        for (User u : users.values()) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password))
                return u;
        }
        return null;
    }

    public boolean registerUser(String userId, String name, String email,
                                String password, String role, String extra) {
        // Check email uniqueness
        for (User u : users.values())
            if (u.getEmail().equalsIgnoreCase(email)) return false;

        User u = switch (role) {
            case "SPORTS_HEAD" -> new SportsHead(userId, name, email, password);
            case "TEACHER"     -> new Teacher(userId, name, email, password);
            default            -> new Student(userId, name, email, password);
        };
        users.put(userId, u);
        saveToDisk();
        return true;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public User getUserById(String id) {
        return users.get(id);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  EQUIPMENT OPERATIONS
    // ══════════════════════════════════════════════════════════════════════════
    public List<Equipment> getAllEquipment() {
        return new ArrayList<>(equipment.values());
    }

    public List<Equipment> searchEquipment(String keyword, String category) {
        List<Equipment> result = new ArrayList<>();
        String kw = keyword.toLowerCase();
        for (Equipment e : equipment.values()) {
            boolean matchKw  = kw.isEmpty() || e.getName().toLowerCase().contains(kw)
                                             || e.getCategory().toLowerCase().contains(kw);
            boolean matchCat = category.isEmpty() || e.getCategory().equalsIgnoreCase(category);
            if (matchKw && matchCat) result.add(e);
        }
        return result;
    }

    public Equipment getEquipmentById(String id) {
        return equipment.get(id);
    }

    public void addEquipment(Equipment e) {
        equipment.put(e.getEquipmentId(), e);
        saveToDisk();
    }

    public void updateEquipment(Equipment e) {
        equipment.put(e.getEquipmentId(), e);
        saveToDisk();
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  REQUEST OPERATIONS
    // ══════════════════════════════════════════════════════════════════════════
    public void saveRequest(Request r) {
        requests.put(r.getRequestId(), r);
        saveToDisk();
    }

    public void updateRequestStatus(String requestId, String status, String reason) {
        Request r = requests.get(requestId);
        if (r == null) return;
        r.setStatus(status);
        if (reason != null && !reason.isEmpty()) r.setRejectionReason(reason);
        saveToDisk();
    }

    public List<String[]> getRequestsWithDetails(String statusFilter) {
        List<String[]> list = new ArrayList<>();
        for (Request r : requests.values()) {
            if (!statusFilter.isEmpty() && !r.getStatus().equals(statusFilter)) continue;
            User u = users.get(r.getUserId());
            Equipment e = equipment.get(r.getEquipmentId());
            list.add(new String[]{
                r.getRequestId(),
                u != null ? u.getName() : r.getUserId(),
                e != null ? e.getName() : r.getEquipmentId(),
                String.valueOf(r.getQuantity()),
                r.getRequiredFrom().toString(),
                r.getRequiredTill().toString(),
                r.getStatus(),
                r.getPurpose() != null ? r.getPurpose() : "",
                r.getRejectionReason() != null ? r.getRejectionReason() : ""
            });
        }
        // Sort newest first
        list.sort((a, b) -> b[0].compareTo(a[0]));
        return list;
    }

    public List<String[]> getRequestsByUser(String userId) {
        List<String[]> list = new ArrayList<>();
        for (Request r : requests.values()) {
            if (!r.getUserId().equals(userId)) continue;
            Equipment e = equipment.get(r.getEquipmentId());
            list.add(new String[]{
                r.getRequestId(),
                e != null ? e.getName() : r.getEquipmentId(),
                String.valueOf(r.getQuantity()),
                r.getRequiredFrom().toString(),
                r.getRequiredTill().toString(),
                r.getStatus(),
                r.getRejectionReason() != null ? r.getRejectionReason() : ""
            });
        }
        list.sort((a, b) -> b[0].compareTo(a[0]));
        return list;
    }

    public Request getRequestById(String id) {
        return requests.get(id);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  ISSUANCE OPERATIONS
    // ══════════════════════════════════════════════════════════════════════════
    public void saveIssuance(Issuance i) {
        issuances.put(i.getIssuanceId(), i);
        saveToDisk();
    }

    public void recordReturn(String issuanceId, String returnDate, String condition) {
        Issuance i = issuances.get(issuanceId);
        if (i == null) return;
        i.setReturnDate(LocalDate.parse(returnDate));
        i.setConditionOnReturn(condition);
        saveToDisk();
    }

    public List<String[]> getActiveIssuances() {
        List<String[]> list = new ArrayList<>();
        for (Issuance i : issuances.values()) {
            if (i.getReturnDate() != null) continue; // already returned
            User u = users.get(i.getUserId());
            Equipment e = equipment.get(i.getEquipmentId());
            list.add(new String[]{
                i.getIssuanceId(),
                u != null ? u.getName() : i.getUserId(),
                e != null ? e.getName() : i.getEquipmentId(),
                String.valueOf(i.getQuantityIssued()),
                i.getIssueDate().toString(),
                i.getDueDate().toString(),
                e != null ? String.valueOf(e.getFinePerDay()) : "50.0",
                i.getEquipmentId(),
                i.getUserId()
            });
        }
        return list;
    }

    public Issuance getIssuanceById(String id) {
        return issuances.get(id);
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  FINE OPERATIONS
    // ══════════════════════════════════════════════════════════════════════════
    public void saveFine(Fine f) {
        fines.put(f.getFineId(), f);
        saveToDisk();
    }

    public List<String[]> getFinesByUser(String userId) {
        List<String[]> list = new ArrayList<>();
        for (Fine f : fines.values()) {
            if (!f.getUserId().equals(userId)) continue;
            list.add(new String[]{
                f.getFineId(), f.getIssuanceId(),
                String.format("%.2f", f.getAmount()),
                f.getReason(), f.getStatus(), f.getFineDate().toString()
            });
        }
        return list;
    }

    public List<String[]> getAllFines() {
        List<String[]> list = new ArrayList<>();
        for (Fine f : fines.values()) {
            User u = users.get(f.getUserId());
            list.add(new String[]{
                f.getFineId(),
                u != null ? u.getName() : f.getUserId(),
                String.format("%.2f", f.getAmount()),
                f.getReason(), f.getStatus(), f.getFineDate().toString()
            });
        }
        return list;
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  NOTIFICATION OPERATIONS
    // ══════════════════════════════════════════════════════════════════════════
    public void saveNotification(Notification n) {
        notifications.put(n.getNotificationId(), n);
        saveToDisk();
    }

    public List<String[]> getNotificationsForUser(String userId) {
        List<String[]> list = new ArrayList<>();
        for (Notification n : notifications.values()) {
            if (!n.getUserId().equals(userId)) continue;
            list.add(new String[]{
                n.getNotificationId(), n.getContent(),
                n.getType(), n.getDateSent().toString(),
                n.isRead() ? "1" : "0"
            });
        }
        list.sort((a, b) -> b[3].compareTo(a[3])); // newest first
        return list.size() > 20 ? list.subList(0, 20) : list;
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  AUDIT LOG
    // ══════════════════════════════════════════════════════════════════════════
    public void logAction(String userId, String action, String target, String desc) {
        auditLog.add(new String[]{
            LocalDateTime.now().toString(), userId, action, target, desc
        });
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  DASHBOARD STATS
    // ══════════════════════════════════════════════════════════════════════════
    public int[] getDashboardStats() {
        int pending  = (int) requests.values().stream().filter(r -> "PENDING".equals(r.getStatus())).count();
        int borrowed = (int) issuances.values().stream().filter(i -> i.getReturnDate() == null).count();
        int totalEq  = equipment.size();
        int unpaidFines = (int) fines.values().stream().filter(f -> "PENDING".equals(f.getStatus())).count();
        return new int[]{pending, borrowed, totalEq, unpaidFines};
    }
}
