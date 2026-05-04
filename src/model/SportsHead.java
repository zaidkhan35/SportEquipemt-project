package model;

public class SportsHead extends User {
    private String clubId;

    public SportsHead(String userId, String name, String email, String password) {
        super(userId, name, email, password, "SPORTS_HEAD");
    }

    @Override public void login()       { System.out.println("SportsHead login: " + name); }
    @Override public void viewHistory() { System.out.println("Viewing admin history"); }

    public void approveRequest()          {}
    public void manageEquipment()         {}
    public void issueEquipment()          {}
    public void scheduleMaintenace()      {}
    public void generateInventoryReport() {}
    public void manageInventory()         {}

    public String getClubId() { return clubId; }
    public void setClubId(String c) { this.clubId = c; }
}
