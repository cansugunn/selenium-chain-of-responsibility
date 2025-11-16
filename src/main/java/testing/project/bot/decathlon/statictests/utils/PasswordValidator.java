package testing.project.bot.decathlon.statictests.utils;

public class PasswordValidator {

    public static boolean isValidPassword(String password) {

        if (password == null || password.length() < 8 || password.length() > 48 || password.contains(" "))
            return false;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        // Check for required character types
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if ("!@#$%^&*()_+[]{}|;:',.<>?/`~-=\\\"".contains(String.valueOf(c))) hasSpecial = true;
        }

        // Must contain all required character types
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
}
