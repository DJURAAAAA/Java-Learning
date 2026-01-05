package services;
import models.*;

public class LoyaltyService {
    public void addPoints(User user , int amount){
          if(user.usedCard()){
              double points = amount * 100 / 0.10;
              user.setPoints(points);
          }
          else{
              System.out.println("Member need to use loyality card for points !");
          }
    }

}
