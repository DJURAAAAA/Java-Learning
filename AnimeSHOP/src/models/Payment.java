package models;

public class Payment {
    private int id;
    private Order order;
    private User user;
    private double amount;

    public void pay(double amount , double loyalPoints){

        if((amount + loyalPoints) >= order.getTotalPrice()){
            System.out.println("SUCCESS ! Your cash back is : " + (order.getTotalPrice()-amount));
        }
        else{
            System.out.println("FAIL ! You dont have enough cash !");
        }
    }
}
