package testing.project.bot.decathlon.statictests.utils;

public class CommentValidator {

    public static boolean isValidComment(String comment) {
        if (comment == null || comment.length() == 0) return false;
        return comment.length() <= 3000;
    }
}