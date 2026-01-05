import java.util.*;
import controller.Controller;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Controller c = new Controller();
        while(true) {
            System.out.println("1.Dodaj proizvod");
            System.out.println("2.Dodaj korisnika");
            System.out.println("3.Napravi porudzbinu");
            System.out.println("4.Plati porudzbinu");
            System.out.println("5.Ispisi stanje(proizvodi , korisnici ...)");
            System.out.println("6.Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            if(choice == 1) {
                System.out.println("Unesi naziv proizvoda : ");
                String naziv = sc.nextLine();
                System.out.println("Unesi cenu proizvoda :");
                String cena = sc.nextLine();
                c.dodavanjeProizvoda(naziv , Integer.parseInt(cena));
            }
            else if(choice == 2){
                System.out.println("Unesi ime korisnika : ");
                String ime = sc.nextLine();
                System.out.println("Unesi email korisnika : ");
                String email = sc.nextLine();
                System.out.println("Unesi pocetne poene : ");
                String poeni = sc.nextLine();
                System.out.println("Da li imate karticu nasu (false , true) : ");
                boolean haveCard = sc.nextBoolean();
                c.dodavanjeKorisnika(ime , email , Double.parseDouble(poeni) ,  haveCard);
            }
            else if(choice == 3){
                System.out.println("FORMAT UNOSA : 1/2/3/4/5 unosivate id proizvoda nista vise !");
                String listaNamernica = sc.nextLine();
                c.prikazivanjeProizvoda();
                c.pravljenjePorudzbine(listaNamernica);
            }
            else if(choice == 4){
                System.out.println("Unesite koliko placate : ");
                String koliko = sc.nextLine();
                c.naplatiPorudzbinu(Double.parseDouble(koliko));
            }
            else if(choice == 5){
                System.out.println("Lista svih proizvoda i korisnika !");
                System.out.println("------------------------------------");
            }
            else if(choice == 6){
                break;
            }
            else{
                System.out.println("Opciju koju ste uneli trenutno nepostoji molim Vas pokusajte drugu opciju !");
            }
        }
    }
}
