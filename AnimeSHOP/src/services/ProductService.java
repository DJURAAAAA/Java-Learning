package services;

import models.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class ProductService {
    private ArrayList<Product> products = new ArrayList<>();
    private HashMap<Integer, Double> indexPrice = new HashMap<>();
    private HashMap<String, Integer> nameStock = new HashMap<>();

    public void addProduct(String name, double price){
        Random rand = new Random();
        int stock = rand.nextInt(0, 10);
        int id = products.size(); // ID automatski
        Product product = new Product(id, name, price, stock);
        products.add(product);
        indexPrice.put(id, price);
        nameStock.put(name, stock);
        System.out.println("Proizvod " + name + " dodat sa ID: " + id + " i stock: " + stock);
    }

    public void showProduct(){
        System.out.println("=== Lista proizvoda ===");
        for(Product p : products){
            System.out.println("ID: " + p.getID() + " | Name: " + p.getName() + " | Price: " + p.getPrice() + " | Stock: " + p.getStock());
        }
        System.out.println("------------------------");
    }

    public double createCard(ArrayList<Integer> index){
        double total = 0.0;
        for(Integer i : index){
            if(indexPrice.containsKey(i)){
                total += indexPrice.get(i);
            }
        }
        return total;
    }
}
