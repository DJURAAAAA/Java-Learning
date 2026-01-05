package services;

public class CheckErrors {

    // Provera praznog inputa
    public boolean isEmptyInput(String input) {
        return input == null || input.trim().isEmpty();
    }

    // Da li ima brojeve
    public boolean hasNumbers(String input) {
        return input.matches(".*\\d.*");
    }

    // Da li ima slova
    public boolean hasLetters(String input) {
        return input.matches(".*[a-zA-Z].*");
    }

    // Provera email formata
    public boolean validateEmail(String email) {
        return email.contains("@") && email.endsWith(".com");
    }
}
