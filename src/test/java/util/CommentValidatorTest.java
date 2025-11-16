package util;

import org.junit.Test;
import testing.project.bot.decathlon.statictests.utils.CommentValidator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class CommentValidatorTest {

    @Test
    public void testNullComment() {
        assertFalse(CommentValidator.isValidComment(null)); // null input
    }

    @Test
    public void testEmptyComment() {
        assertFalse(CommentValidator.isValidComment("")); // empty string
    }

    @Test
    public void testWhitespaceOnlyComment() {
        assertTrue(CommentValidator.isValidComment("     ")); // only spaces
    }

    @Test
    public void testMinBoundary() {
        assertTrue(CommentValidator.isValidComment("a")); // 1 character
    }

    @Test
    public void testValidLongComment() {
        String comment = "a".repeat(2999);
        assertTrue(CommentValidator.isValidComment(comment));
    }

    @Test
    public void testMaxBoundary() {
        String comment = "a".repeat(3000);
        assertTrue(CommentValidator.isValidComment(comment));
    }

    @Test
    public void testOverBoundary() {
        String comment = "a".repeat(3001);
        assertFalse(CommentValidator.isValidComment(comment));
    }
}
