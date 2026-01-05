package services;
import models.*;
import java.util.ArrayList;
import java.util.Random;
public class ProductService {
    Random rand = new Random();
    public void addProduct(int id , String nameProduct , double price , Order order){
        ArrayList<Product> produkti = new ArrayList<>(order.getProduct());
        int randStock = rand.nextInt(0 ,10);
        Product product = new Product( id , nameProduct , price , randStock);
        produkti.add(product);
    }
}
