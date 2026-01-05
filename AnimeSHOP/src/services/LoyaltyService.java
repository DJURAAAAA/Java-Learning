package services;

import models.User;

public class LoyaltyService {

    private User currentUser;

    // Dodavanje poena
    public void addPoints(double amount){
        if(currentUser != null && currentUser.isUsedCard()){
            double earnedPoints = amount * 0.20; // 20% od ukupnog iznosa
            currentUser.upPoints(earnedPoints);
            System.out.println("Uspesno dodati poeni: " + earnedPoints);
        }
    }

    // Povlacenje poena
    public double redeemPoints(double totalCost){
        if(currentUser != null && currentUser.isUsedCard()){
            if(currentUser.getPoints() >= totalCost){
                currentUser.upPoints(-totalCost);
                return totalCost;
            } else {
                double allPoints = currentUser.getPoints();
                currentUser.upPoints(-allPoints);
                return allPoints;
            }
        }
        return 0;
    }

    public void setCurrentUser(User user){
        this.currentUser = user;
    }
}
