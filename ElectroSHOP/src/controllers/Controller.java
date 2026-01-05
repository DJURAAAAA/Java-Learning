package controllers;
import models.*;
import services.*;

import java.util.ArrayList;
import java.util.Random; //ovo ce nam biti da nasumicno imamo kolicinu proizvoda
public class Controller {
    Controller controller;
    LoyaltyService  ls = new LoyaltyService();
    ProductService ps = new ProductService();
    User user =  new User();
    Payment payment = new Payment();
    Order order = new Order();
    Discount discount = new Discount();
    Random rand = new Random();
    public void addProduct(int id , String np , int pp , ){

    }
    public boolean convertString_Numbers(String randomString){ //pokusavamo da pretvorimo string u broj !
        try{
            Integer numberTry = Integer.parseInt(randomString);
            return true; // znaci sadrzi broj
        }
        catch(NumberFormatException e){
            return false; // ne sadrzi broj
        }
    }
}
