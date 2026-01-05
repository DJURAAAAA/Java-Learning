import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public void addMember(Member m) {
        members.add(m);
    }

    public boolean bookExists(String title) {
        return books.stream().anyMatch(b -> b.getTitle().equalsIgnoreCase(title));
    }

    public Book getBook(String title) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    public void loanBook(String memberName, String bookTitle) {
        Book b = getBook(bookTitle);

        if (b == null) {
            System.out.println("Book not found!");
            return;
        }

        if (b.isLoaned()) {
            System.out.println("Book already loaned!");
            return;
        }

        b.setLoaned(true);

        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"));

        loans.add(new Loan(date, memberName, bookTitle));

        System.out.println("Book loaned successfully!");
    }

    public void printBooks() {
        books.stream()
                .sorted(Comparator.comparingInt(Book::getYear))
                .forEach(b -> {
                    System.out.println(b.getTitle() + " | " + b.getAuthor() + " | " + b.getYear());
                });
    }

    public void printMembers() {
        members.forEach(m ->
                System.out.println(m.getName() + " | ID: " + m.getId())
        );
    }

    public void printLoans() {
        loans.forEach(l ->
                System.out.println(l.getMemberName() + " loaned " + l.getBookTitle()
                        + " on " + l.getDate())
        );
    }

    public void searchByYear(int year) {
        boolean found = false;

        for (Book b : books) {
            if (b.getYear() == year) {
                System.out.println(b.getTitle() + " - " + b.getYear());
                found = true;
            }
        }

        if (!found) System.out.println("No books found for year: " + year);
    }

    public void searchByAuthor(String author) {
        boolean found = false;

        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                System.out.println(b.getTitle() + " - " + b.getAuthor());
                found = true;
            }
        }

        if (!found) System.out.println("No books found for author: " + author);
    }
}
