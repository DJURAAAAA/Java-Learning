package models;

public class Anime {
    private int id;
    private String title;
    private int episodes;
    private double rating;
    private double price;
    public Anime(int id, String title, int episodes, double rating , double price) {
        this.id = id;
        this.title = title;
        this.episodes = episodes;
        this.rating = rating;
        this.price = price;
    }
    public int getID(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public int getEpisodes(){
        return episodes;
    }
    public double getRating(){
        return rating;
    }
    public double getPrice(){
        return price;
    }
}
