package models;

public class Product {
    private int id;
    private String name;
    private double price;
    private int stock;
    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getName() { return name; }
    public int getID() { return id; }
    public double getPrice() { return price; }

}
