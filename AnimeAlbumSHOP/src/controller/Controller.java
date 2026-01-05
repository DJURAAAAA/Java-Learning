package controller;

import services.*;
import models.*;
import java.util.ArrayList;

public class Controller {
    AnimeService animeService = new AnimeService();
    CheckErrors checkErrors = new CheckErrors();
    PaymentService paymentService = new PaymentService();
    UserService userService = new UserService();
    OrderService orderService = new OrderService();
    Order orderObject = orderService.getOrderObject();
    public void dodavanjeAnime(String title , int episodes , double rating , double price){
        if(checkErrors.isEmptyInput(title) || checkErrors.isEmptyInput(String.valueOf(episodes)) || checkErrors.isEmptyInput(String.valueOf(rating)) || checkErrors.isEmptyInput(String.valueOf(price))){
            System.out.println("Molim vas popunite sva polja !");
        }
        else if(checkErrors.hasNumbers(title) || checkErrors.hasLetters(String.valueOf(episodes)) || checkErrors.hasLetters(String.valueOf(rating)) || checkErrors.hasLetters(String.valueOf(price))){
            System.out.println("Naslov ne moze da sadrzi brojeve i epizove , rejting i cena nesmeju imati slova u sebi !");
        }
        else{
            animeService.addAnime(title , episodes , rating , price);
        }
    }

    public void dodavanjeKorisnika(String name , String email , boolean membership){
        if(checkErrors.isEmptyInput(name) || checkErrors.isEmptyInput(String.valueOf(email))  || checkErrors.isEmptyInput(String.valueOf(membership))){
            System.out.println("Molim vas popunite sva polja !");
        }
        else if(checkErrors.hasNumbers(name) || checkErrors.hasNumbers(String.valueOf(membership))){
            System.out.println("Ime ne moze sadrzati brojeve i clanstvo je samo true(ima) ili false(nema)");
        }
        else if(checkErrors.validateEmail(email) == false){
            System.out.println("GRESKA U FORMATU GMAIL - A !!!");
            System.out.println("Ispravan format : ime@gmail.com");
        }
        else{
            userService.addUser(name, email, membership);
        }
    }
    public void napraviPorudzbinu(String indexs , String koPorucuje){
        if(checkErrors.isEmptyInput(indexs) || checkErrors.isEmptyInput(String.valueOf(koPorucuje))){
            System.out.println("NESME BITI PRAZNO POLJE");
            return;
        }

        String[] indexArray = indexs.trim().split("/");
        ArrayList<Integer> intList = new ArrayList<>();
        for (String s : indexArray) {
            try {
                intList.add(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                System.out.println("GRESKA: '" + s + "' nije validan broj!");
                return;
            }
        }
        orderService.createOrder(userService.getUserObject() , intList , animeService.getAddedAnimeList() , orderObject , koPorucuje , userService.getAddedUsersList());
    }
    public void naplatiKorisniku(double kolikoPlaca , String koKupuje){
        paymentService.payOrder(orderObject , kolikoPlaca , orderService.calculateTotal(orderObject) , koKupuje);
    }
    public void animeDostupni(){ // da moze korisnik da vidi sta imamo od anime-a
        animeService.showAnime();
    }
    public double ukupnoZaPlacanje(){
        return orderService.calculateTotal(orderObject);
    }
    public void prikazivanjeAnimeKorisnik(){
        animeService.showAnime();
        userService.showUsers();
    }
}
