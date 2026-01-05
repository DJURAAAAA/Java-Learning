package services;

import models.User;
import java.util.ArrayList;

public class UserService {
    private ArrayList<User> users = new ArrayList<>();

    public void addUser(String name, String email, double points, boolean usedCard){
        int id = users.size(); // ID raste automatski
        User user = new User(id, name, email, points, usedCard);
        users.add(user);
        System.out.println("Korisnik " + name + " dodat sa ID: " + id);
    }

    public void showUsers(){
        System.out.println(" --- Users list --- ");
        for(User user : users){
            System.out.println("ID: " + user.getId());
            System.out.println("Name: " + user.getName());
            System.out.println("Email: " + user.getEmail());
            System.out.println("Points: " + user.getPoints());
            System.out.println("Used Card: " + user.isUsedCard());
            System.out.println("------------------------------------");
        }
    }

    public ArrayList<User> getUsers(){
        return users;
    }
}
