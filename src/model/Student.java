package model;

public class Student extends User {
    private String program;
    private int semester;

    public Student(String userId, String name, String email, String password) {
        super(userId, name, email, password, "STUDENT");
    }

    @Override public void login()       { System.out.println("Student login: " + name); }
    @Override public void viewHistory() { System.out.println("Viewing student history"); }

    public void submitRequest()   {}
    public void returnEquipment() {}
    public void reportDamage()    {}

    public String getProgram()  { return program; }
    public int getSemester()    { return semester; }
    public void setProgram(String p) { this.program = p; }
    public void setSemester(int s)   { this.semester = s; }
}
