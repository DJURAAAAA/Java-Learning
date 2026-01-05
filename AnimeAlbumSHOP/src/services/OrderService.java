package services;

import models.Order;
import models.User;
import models.Anime;
import java.util.ArrayList;

public class OrderService {
    public Order getOrderObject(){
        return new Order();
    }
    public void createOrder(User user , ArrayList<Integer> animeIds , ArrayList<Anime> allAnimes , Order order , String koPorucuje , ArrayList<User> userList){
        String buyerName = koPorucuje;
        ArrayList<Anime> buyedAnimes = new ArrayList<>(order.getAnimeList());
        for(int i = 0; i < animeIds.size(); i++){
            for(int j = 0; j < allAnimes.size(); j++){
                if (animeIds.get(i) == allAnimes.get(j).getID()) {
                    buyedAnimes.add(allAnimes.get(j));
                }

            }
        }
        if(buyedAnimes.isEmpty()){
            System.out.println("Doslo je do greske u obradi zahteva...");
        }
        else{
            int trenutniID = userList.size();
            user.setId(trenutniID);
            user.setName(buyerName);
            user.setEmail(""); // nemamo od porucioca mail pa zato je prazan
            user.setMembership(true); // ko poruci nas je stalan clan
            order.setOrderName(buyerName);
            order.setAnimeList(buyedAnimes);
            System.out.println("Uspesno je dodato u listu !");
        }
    }
    public double calculateTotal(Order order){
        double totalCost = 0;
            for(int i = 0; i < order.getAnimeList().size(); i++){
                totalCost += order.getAnimeList().get(i).getPrice();
            }
            return totalCost > 0 ? totalCost : 0;
    }
}
