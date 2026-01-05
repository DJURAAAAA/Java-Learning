package services;

import models.Anime;
import models.Order;

import java.util.ArrayList;
import java.util.Arrays;

public class PaymentService {
    public void payOrder(Order order , double amountPaid , double totalCashPay , String koKupuje){
           for(Anime anime:order.getAnimeList()){
               System.out.println("Hello " + order.getOrderName() + " ! this is your items you want to buy :D");
               System.out.println("All list of your animes your going to buy : ");
               System.out.println("("+anime.getID()+") -> " + anime.getTitle() + "("+anime.getEpisodes()+") == > " +anime.getRating()+ " RATE ! : cost - " + anime.getPrice());
           }
           if(amountPaid >= totalCashPay){
               order.setAnimeList(new ArrayList<>()); // kad je sve kupljeno brisemo listu !
               System.out.println(" YEY ! ," + koKupuje + " is succesfully buyed all animes . Please visit our shop again !");
               if((amountPaid - totalCashPay) > 0){
                   System.out.println("Your cash back is : " + (amountPaid - totalCashPay));
               }
           }
           else{
               System.out.println("You have not enough money");
           }
    }
}
