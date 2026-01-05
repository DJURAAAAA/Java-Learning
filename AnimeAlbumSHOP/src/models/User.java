package models;

public class User {
    private int id;
    private String name;
    private String email;
    private boolean membership;
    public User(int id, String name, String email, boolean membership) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.membership = membership;
    }
    public User(){

    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public boolean isMembership() {
        return membership;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setMembership(boolean membership) {
        this.membership = membership;
    }
}
