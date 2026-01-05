package models;

import java.util.ArrayList;

public class Order {
    private int id;
    private User user;
    private String orderName;
    ArrayList<Anime> animeList = new ArrayList<Anime>();
    private double totalPrice;
    public Order(){

    }
    public ArrayList<Anime> getAnimeList() {
        return animeList;
    }
    public void setAnimeList(ArrayList<Anime> animeList) {
        this.animeList = animeList;
    }
    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }
    public String getOrderName() {
        return orderName;
    }
}
