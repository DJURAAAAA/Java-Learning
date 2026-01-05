package models;
import java.awt.*;
import java.util.ArrayList;
public class Order {
    private int id;
    private User user;
    ArrayList<Product> products = new ArrayList<>();
    private double totalPrice;
    public ArrayList<Product> getProduct(){
        return products;
    }
    public void setID(int id){
        this.id = id;
    }
    public double getTotalPrice(){
        return totalPrice;
    }
    public void setTotalPrice(double total_price){
        this.totalPrice = total_price;
    }
}
