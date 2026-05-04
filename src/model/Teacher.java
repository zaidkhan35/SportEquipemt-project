package model;

public class Teacher extends User {
    private String department;

    public Teacher(String userId, String name, String email, String password) {
        super(userId, name, email, password, "TEACHER");
    }

    @Override public void login()       { System.out.println("Teacher login: " + name); }
    @Override public void viewHistory() { System.out.println("Viewing teacher history"); }

    public void submitRequest()   {}
    public void returnEquipment() {}

    public String getDepartment() { return department; }
    public void setDepartment(String d) { this.department = d; }
}
