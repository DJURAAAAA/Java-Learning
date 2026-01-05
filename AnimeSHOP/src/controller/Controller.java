package controller;

import models.Order;
import models.Payment;
import models.User;
import services.*;

import java.util.ArrayList;

public class Controller {

    // Servisi i objekti koje koristi Controller
    private CheckErrors error = new CheckErrors();
    private Payment payment = new Payment();
    private Order order = new Order();
    private ProductService productService = new ProductService();
    private LoyaltyService loyaltyService = new LoyaltyService();
    private UserService userService = new UserService();

    // ===== Dodavanje proizvoda =====
    public void dodavanjeProizvoda(String naziv, double cena){
        // Validacija inputa
        if(error.isEmptyInput(naziv) || cena <= 0){
            System.out.println("SVA POLJA MORAJU BITI POPUNJENA I CENA MORA BITI VECA OD 0!");
            return;
        }

        if(error.hasNumbers(naziv)){
            System.out.println("Naziv proizvoda ne sme sadrzati brojeve!");
            return;
        }

        // Ako je validno, poziva servis koji dodaje proizvod
        productService.addProduct(naziv, cena);
    }

    // ===== Dodavanje korisnika =====
    public void dodavanjeKorisnika(String name, String email, double points, boolean usedCard){
        // Validacija inputa
        if(error.isEmptyInput(name) || error.isEmptyInput(email)){
            System.out.println("Polja moraju biti sva popunjena!");
            return;
        }

        if(error.hasNumbers(name)){
            System.out.println("Ime korisnika ne sme imati brojeve!");
            return;
        }

        if(!error.validateEmail(email)){
            System.out.println("GRESKA U FORMATU EMAIL-A! Primer: ime@gmail.com");
            return;
        }

        // Poziva servis za dodavanje korisnika
        userService.addUser(name, email, points, usedCard);
    }

    // ===== Pravljenje porudzbine =====
    public void pravljenjePorudzbine(String indexs){
        if(error.isEmptyInput(indexs)){
            System.out.println("NESME BITI PRAZNO POLJE");
            return;
        }

        String[] indexArray = indexs.split("/");
        ArrayList<Integer> intList = new ArrayList<>();
        for (String s : indexArray) {
            try {
                intList.add(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                System.out.println("GRESKA: '" + s + "' nije validan broj!");
                return;
            }
        }

        // Poziva servis koji racuna ukupnu cenu porudzbine
        double total = productService.createCard(intList);
        // Dodaje poene korisniku preko LoyaltyService
        loyaltyService.addPoints(total);
        System.out.println("Ukupno za porudzbinu: " + total);
    }

    // ===== Prikaz proizvoda =====
    public void prikazivanjeProizvoda(){
        productService.showProduct();
    }

    // ===== Naplata porudzbine =====
    public void naplatiPorudzbinu(double totalCashPaying){
        if(totalCashPaying <= 0){
            System.out.println("POLJE NESME BITI PRAZNO I MORA BITI VECE OD 0");
            return;
        }

        double pointsRedeemed = loyaltyService.redeemPoints(totalCashPaying);
        payment.pay(totalCashPaying, pointsRedeemed);
    }

    // ===== Prikaz korisnika =====
    public void prikazivanjeKorisnika(){
        userService.showUsers();
    }
}
