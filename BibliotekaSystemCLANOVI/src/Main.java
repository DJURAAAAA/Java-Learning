import java.util.Random;
import java.util.Scanner;

public class Main {
    public static long createID() {
        return 100000 + (long)(Math.random() * 900000);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library lib = new Library();

        while (true) {

            System.out.println("1. Add book");
            System.out.println("2. Add member");
            System.out.println("3. Loan book");
            System.out.println("4. Print books");
            System.out.println("5. Print members");
            System.out.println("6. Print loans");
            System.out.println("7. Search by year");
            System.out.println("8. Search by author");
            System.out.println("9. Exit");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.println("Title:");
                String t = input.nextLine();

                System.out.println("Author:");
                String a = input.nextLine();

                System.out.println("Year:");
                int y = input.nextInt();
                input.nextLine();

                lib.addBook(new Book(t, a, y));
            }

            else if (choice == 2) {
                System.out.println("Name:");
                String n = input.nextLine();
                lib.addMember(new Member(n, createID()));
            }

            else if (choice == 3) {
                System.out.println("Member name:");
                String m = input.nextLine();

                System.out.println("Book title:");
                String b = input.nextLine();

                lib.loanBook(m, b);
            }

            else if (choice == 4) lib.printBooks();
            else if (choice == 5) lib.printMembers();
            else if (choice == 6) lib.printLoans();
            else if (choice == 7) {
                System.out.println("Enter year:");
                lib.searchByYear(input.nextInt());
                input.nextLine();
            }
            else if (choice == 8) {
                System.out.println("Author:");
                lib.searchByAuthor(input.nextLine());
            }
            else if (choice == 9) break;
        }
    }
}
