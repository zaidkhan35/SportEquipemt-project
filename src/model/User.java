package model;

public abstract class User {
    protected String userId;
    protected String name;
    protected String email;
    protected String password;
    protected String role; // "STUDENT", "TEACHER", "SPORTS_HEAD"
    protected String contactNumber;
    protected String profilePicture;

    public User(String userId, String name, String email, String password, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public abstract void login();
    public abstract void viewHistory();

    // Getters & Setters
    public String getUserId()         { return userId; }
    public String getName()           { return name; }
    public String getEmail()          { return email; }
    public String getPassword()       { return password; }
    public String getRole()           { return role; }
    public String getContactNumber()  { return contactNumber; }
    public void setContactNumber(String c) { this.contactNumber = c; }
    public void setName(String n)     { this.name = n; }
    public void setEmail(String e)    { this.email = e; }
    public void setPassword(String p) { this.password = p; }

    @Override
    public String toString() {
        return name + " (" + role + ")";
    }
}
