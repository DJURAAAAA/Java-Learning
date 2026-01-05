import java.util.*;
import controllers.Controller;
public class Main{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Controller control = new Controller();
        String nameProduct , priceProduct = "";
        int id = 0;
        while(true){
            System.out.println(" --- Welcome to the Shopping card ! --- ");
            System.out.println("1.Add product ");
            System.out.println("2.Add user ");
            System.out.println("3.Order product");
            System.out.println("4.Go to pay");
            System.out.println("5.Exit");
            int choice = scan.nextInt();
            scan.nextLine();
            if(choice == 1){
                System.out.println("WARNINGS : This is demo app and we gonna give random stock 0 - 10 ! u cant change it !");
                System.out.println("Enter product name : ");
                nameProduct = scan.nextLine();
                System.out.println("Enter product price : ");
                priceProduct = scan.nextLine();
                if(nameProduct.equals("") || priceProduct.equals("")){
                    System.out.println("ERROR : Please enter product name and price !");
                }
                else if(control.convertString_Numbers(nameProduct)){
                    System.out.println("ERROR : Product can't have numbers in name !");
                }
                else if(control.convertString_Numbers(priceProduct)){
                    control.addProduct(id , nameProduct , Integer.parseInt(priceProduct));// svaka klasa dobija ID da znamo da korisnik ima odmah svuda metode
                    id++; // povecavamo id

                }
            }
        }
    }
}
