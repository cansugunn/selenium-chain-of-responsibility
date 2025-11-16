package testing.project.bot.decathlon.statictests.utils;

public class RegistrationValidator {
    public static boolean canRegister(String email, String password) {
        return EmailValidator.isValidEmail(email) && PasswordValidator.isValidPassword(password);
    }
}
