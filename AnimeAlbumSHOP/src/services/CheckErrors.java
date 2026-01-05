package services;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CheckErrors {
    public boolean isEmptyInput(String input) {
        return input == null || input.trim().isEmpty();
    }

    public boolean hasNumbers(String input) {
        return input.matches(".*\\d.*");
    }

    public boolean hasLetters(String input) {
        return input.matches(".*[a-zA-Z].*");
    }


    public static final Pattern VALID_EMAIL_ADDRESS_REGEX =
            Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,6}$", Pattern.CASE_INSENSITIVE);

    public static boolean validateEmail(String emailStr) {
        Matcher matcher = VALID_EMAIL_ADDRESS_REGEX.matcher(emailStr);
        return matcher.matches();
    }
}
