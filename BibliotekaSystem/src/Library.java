import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!\n");
    }

    public void printBooks() {
        if(books.isEmpty()){
            System.out.println("No books in library.\n");
            return;
        }
        System.out.println("Current books in library:");
        for(Book book : books) {
            book.printBook();
        }
    }

    public void findByAuthor(String author) {
        boolean found = false;
        for(Book book : books) {
            if(book.author.equalsIgnoreCase(author)) {
                book.printBook();
                found = true;
            }
        }
        if(!found) {
            System.out.println("No books found for author: " + author + "\n");
        }
    }

    public void findByYear(int year) {
        boolean found = false;
        for(Book book : books) {
            if(book.year == year) {
                book.printBook();
                found = true;
            }
        }
        if(!found) {
            System.out.println("No books found for year: " + year + "\n");
        }
    }
}
