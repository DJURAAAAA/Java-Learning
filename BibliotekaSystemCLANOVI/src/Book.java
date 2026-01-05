
public class Book {
    private String title;
    private String author;
    private int year;
    private boolean loaned;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.loaned = false;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isLoaned() { return loaned; }

    public void setLoaned(boolean loaned) { this.loaned = loaned; }
}
