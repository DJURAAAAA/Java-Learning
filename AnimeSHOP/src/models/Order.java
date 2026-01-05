package models;

import java.util.ArrayList;
import java.util.HashMap;

public class Order {
    private int id;
    private User user;
    ArrayList<Product> products;
    HashMap<String , Double> nameTotal = new HashMap<>(); // ovo treba za parove, ali ipak necu
    private double totalPrice;

    public double getTotalPrice() {
        return totalPrice;
    }
    public ArrayList<Product> getProducts() {
        return products;
    }
}
