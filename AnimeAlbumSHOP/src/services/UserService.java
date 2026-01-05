package services;
import models.User;

import java.util.ArrayList;

public class UserService {
    ArrayList<User> addedUsersList = new ArrayList<User>();
    public void addUser(String name , String email , boolean membership){
           int id = addedUsersList.size();
           addedUsersList.add(new User(id , name ,email , membership));
    }
    public User getUserObject(){
        return new User();
    }
    public ArrayList<User> getAddedUsersList(){
        return addedUsersList ;
    }
    public void showUsers(){
         for(User u : addedUsersList){
             System.out.println("ID : " + u.getId());
             System.out.println("Name : " + u.getName());
             System.out.println("Email : " + u.getEmail());
             System.out.println("Membership : " + u.isMembership());
             System.out.println("----------------------------------");
         }
    }
}
