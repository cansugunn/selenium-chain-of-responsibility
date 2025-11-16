package testing.project.bot.decathlon.statictests.utils;

public class EmailValidator {

    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;

        // must contain '@'
        if (!email.contains("@")) return false;

        // '@' must appear only once
        int atIndex = email.indexOf('@');
        if (atIndex != email.lastIndexOf('@')) return false;

        // '@' must not be at the beginning or end
        if (atIndex == 0 || atIndex == email.length() - 1) return false;

        // get the domain part after '@'
        String domainPart = email.substring(atIndex + 1);

        // domain must contain '.'
        if (!domainPart.contains(".")) return false;

        // '.' must not be at the beginning or end of the domain
        int dotIndex = domainPart.indexOf('.');
        if (dotIndex == 0 || dotIndex == domainPart.length() - 1) return false;

        // must not contain spaces
        if (email.contains(" ")) return false;

        // valid domain extensions
        String[] validExtensions = {".com", ".net", ".org", ".edu", ".gov",
                ".tr", ".io", ".co", ".ai", ".tech",
                ".dev", ".me", ".info", ".biz", ".app"};

        boolean hasValidExtension = false;
        for (String ext : validExtensions) {
            if (domainPart.endsWith(ext)) {
                hasValidExtension = true;
                break;
            }
        }

        if (!hasValidExtension) return false;

        return true;
    }
}