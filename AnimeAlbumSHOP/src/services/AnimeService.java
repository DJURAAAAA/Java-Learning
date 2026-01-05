package services;


import java.util.ArrayList;
import models.Anime;
public class AnimeService {
    ArrayList<Anime> addedAnimeList = new ArrayList<Anime>();
    public void addAnime(String title , int episodes , double rating , double price){
        int id = addedAnimeList.size();
        addedAnimeList.add(new Anime(id , title , episodes , rating , price));
        System.out.println("Anime sa imenom : " + title + " " + episodes + " " + rating + " " + price + " je uspesno dodat !");
    }
    public ArrayList<Anime> getAddedAnimeList(){
        return addedAnimeList;
    }
    public void showAnime(){
        for(Anime a : addedAnimeList){
            System.out.println("ID : " + a.getID());
            System.out.println("Title : " + a.getTitle());
            System.out.println("Episodes : " + a.getEpisodes());
            System.out.println("Rating : " + a.getRating());
            System.out.println("----------------------------------");
        }
    }
    public void findAnimeById(int id){
        for(Anime a : addedAnimeList){
            if(a.getID() == id){
                System.out.println("ID : " + a.getID());
                System.out.println("Title : " + a.getTitle());
                System.out.println("Episodes : " + a.getEpisodes());
                System.out.println("Rating : " + a.getRating());
            }
            else{
                System.out.println("Anime with ID : " + id + " not found");
            }
        }
    }

}
