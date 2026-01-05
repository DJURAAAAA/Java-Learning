package models;

public class Payment {
    private int id;
    private Order order;
    private double amount; //koliko placa
    public void setID(int id){
        this.id = id;
    }
    public void totalPay(double amount)
    {
        if(order.products.isEmpty()){ // ako je korpa prazna ne naplacujemo
            System.out.println("Shopping card is empty !");
        }
        else if(amount >= order.getTotalPrice()){
            System.out.println("Succesufully payed your cashback is : " + (amount - order.getTotalPrice()));
        }
        else{
            System.out.println("U dont have enough cash !");
        }
    }
}
