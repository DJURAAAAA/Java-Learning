import java.util.Scanner;

public class Main {

    public static boolean containsNumber(String str) {
        return str.matches(".*\\d.*");
    }

    public static boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch(NumberFormatException e) {
            return false;
        }
    }

    public static boolean validateInput(String title, String author, String year) {
        if(title.isEmpty() || author.isEmpty() || year.isEmpty()) {
            System.out.println("All fields must be filled!\n");
            return false;
        }
        if(containsNumber(title)) {
            System.out.println("Book title cannot contain numbers!\n");
            return false;
        }
        if(containsNumber(author)) {
            System.out.println("Author name cannot contain numbers!\n");
            return false;
        }
        if(!isNumeric(year) || year.length() != 4) {
            System.out.println("Year must be a 4-digit number!\n");
            return false;
        }
        int y = Integer.parseInt(year);
        if(y < 1500 || y > 2025) {
            System.out.println("Year must be between 1500 and 2025!\n");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Library library = new Library();
        boolean runProgram = true;

        while(runProgram) {
            System.out.println("1. Add Book");
            System.out.println("2. Print Books");
            System.out.println("3. Search by Author");
            System.out.println("4. Search by Year");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            if(input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine(); // consume newline
            } else {
                System.out.println("Please enter a valid number (1-5)\n");
                input.nextLine(); // discard invalid input
                continue;
            }

            switch(choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = input.nextLine();
                    System.out.print("Enter author name: ");
                    String author = input.nextLine();
                    System.out.print("Enter year of publication: ");
                    String year = input.nextLine();

                    if(validateInput(title, author, year)) {
                        System.out.print("Are you sure you want to add this book? (Y/N): ");
                        String confirm = input.nextLine();
                        if(confirm.equalsIgnoreCase("Y")) {
                            library.addBook(new Book(title, author, Integer.parseInt(year)));
                        } else {
                            System.out.println("Book not added.\n");
                        }
                    }
                    break;

                case 2:
                    library.printBooks();
                    break;

                case 3:
                    System.out.print("Enter author name to search: ");
                    String searchAuthor = input.nextLine();
                    library.findByAuthor(searchAuthor);
                    break;

                case 4:
                    System.out.print("Enter year to search: ");
                    String searchYear = input.nextLine();
                    if(isNumeric(searchYear)) {
                        library.findByYear(Integer.parseInt(searchYear));
                    } else {
                        System.out.println("Invalid year input!\n");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program. Goodbye!");
                    runProgram = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-5.\n");
            }
        }
    }
}
