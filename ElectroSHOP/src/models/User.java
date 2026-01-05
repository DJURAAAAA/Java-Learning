package models;

public class User {
    private int id;
    private String email;
    private double points;
    private boolean usedCard;
    public boolean usedCard(){
        return usedCard; //ako je koristio karticu dobija poene !
    }
    public void setPoints(double points){
        this.points = points;
    }
    public void setID(int id){
        this.id = id;
    }
    public double getPoints(){ return points;}
    public String getEmail(){ return email;}

}
