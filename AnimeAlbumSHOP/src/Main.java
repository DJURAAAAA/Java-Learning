import controller.Controller;
import java.util.*;
public class Main{
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        Controller c = new Controller();
        String naslovAnime , unosIndex , ime , email , clan , brojEpizoda , rejting , cenaAnime , kolikoPlaca , imeKupca = "" , potvrdaKupca= "";
        while(true){
            System.out.println("1.Dodaj anime");
            System.out.println("2.Dodaj korisnika");
            System.out.println("3.Napravi porudjbinu");
            System.out.println("4.Naplati");
            System.out.println("5.Prikaz svih anime/korisnika");
            System.out.println("6.Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            if(choice == 1){
                System.out.println("Unesi ime anime-a : ");
                naslovAnime = sc.nextLine();
                System.out.println("Unesi broj epizoda : ");
                brojEpizoda = sc.nextLine();
                System.out.println("Unesi rejting : ");
                rejting = sc.nextLine();
                System.out.println("Unesi cenu : ");
                cenaAnime = sc.nextLine();
                c.dodavanjeAnime(naslovAnime , Integer.parseInt(brojEpizoda) , Double.parseDouble(rejting) , Double.parseDouble(cenaAnime));
            }
            else if(choice == 2){
                System.out.println("Unesi ime korisnika : ");
                ime = sc.nextLine();
                System.out.println("Unesi email korisnika : ");
                email = sc.nextLine();
                System.out.println("Unesi clan korisnika true - da , false - ne: ");
                clan = sc.nextLine();
                c.dodavanjeKorisnika(ime , email , Boolean.parseBoolean(clan));
            }
            else if(choice == 3){
                System.out.println("LISTA SVIH DOSTUPNIH ANIME-A :");
                c.animeDostupni();
                System.out.println("Molim te unesi ovim FORMATOM : 1/3/6/5 itd ali nemoj zavrsiti sa / !");
                unosIndex = sc.nextLine();
                System.out.println("Kako se zoves ? : ");
                imeKupca = sc.nextLine();
                c.napraviPorudzbinu(unosIndex , imeKupca);
            }
            else if(choice == 4){
                System.out.println("Ukupno za placanje je : " + c.ukupnoZaPlacanje());
                System.out.println("Koliko placas ? : ");
                kolikoPlaca = sc.nextLine();
                System.out.println("Mozes li ponoviti kako se zoves ?  : ");
                potvrdaKupca = sc.nextLine();
                if(imeKupca.equalsIgnoreCase(potvrdaKupca)){
                    c.naplatiKorisniku(Double.parseDouble(kolikoPlaca) , imeKupca);
                }
                else{
                    System.out.println("Korisnik : " + potvrdaKupca + " nema nista poruceno kod nas !");
                }

            }
            else if(choice == 5){
                System.out.println("Prikaz svih anime/korisnika");
                c.prikazivanjeAnimeKorisnik();
            }
            else if(choice == 6){
                System.out.println("=== Dovidjenja svratite nam opet ! ===");
                break;
            }
            else{
                System.out.println("Ukucali ste ne vazecu opciju pokusajte ponovo !");
            }

        }
    }
}
