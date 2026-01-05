package models;

public class User {
    private int id;
    private String name;
    private String email;
    private double points;
    private boolean usedCard;
    public User(int id, String name, String email, double points , boolean usedCard){
        this.id = id;
        this.name = name;
        this.email = email;
        this.points = points;
        this.usedCard = usedCard;
    }
    public boolean isUsedCard() {
        return usedCard;
    }
    public void upPoints(double gotPoints){
        this.points += gotPoints;
    }
    public double getPoints() { return this.points; }
    public String getName() {return this.name;}
    public String getEmail() {return this.email;}
    public int getId() {return this.id;}

}
