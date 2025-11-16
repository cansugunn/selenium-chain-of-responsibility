package util;

import org.junit.Test;
import testing.project.bot.decathlon.statictests.utils.PasswordValidator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class PasswordValidatorTest {

    // Valid password
    @Test
    public void testValidPassword() {
        assertTrue(PasswordValidator.isValidPassword("Test123!"));
    }

    // Invalid cases - equivalence partitioning
    @Test
    public void testMissingUppercase() {
        assertFalse(PasswordValidator.isValidPassword("test123!")); // missing uppercase
    }

    @Test
    public void testMissingLowercase() {
        assertFalse(PasswordValidator.isValidPassword("TEST123!")); // missing lowercase
    }

    @Test
    public void testMissingDigit() {
        assertFalse(PasswordValidator.isValidPassword("TestTest!")); // missing digit
    }

    @Test
    public void testMissingSpecialChar() {
        assertFalse(PasswordValidator.isValidPassword("Test1234")); // missing special character
    }

    @Test
    public void testWithWhitespace() {
        assertFalse(PasswordValidator.isValidPassword("Test 123!")); // contains space
    }

    // Boundary value analysis

    @Test
    public void testTooShort() {
        assertFalse(PasswordValidator.isValidPassword("T1a!abc")); // 7 characters
    }

    @Test
    public void testMinLength() {
        assertTrue(PasswordValidator.isValidPassword("T1a!abcd")); // 8 characters
    }

    @Test
    public void testNearToMinLength() {
        assertTrue(PasswordValidator.isValidPassword("T1a!abcde")); // 9 characters
    }


    @Test
    public void testNearToMaxLength() {
        String pwd = "T1a!" + "a".repeat(43); // 47 characters
        assertTrue(PasswordValidator.isValidPassword(pwd));
    }

    @Test
    public void testMaxLength() {
        String pwd = "T1a!" + "a".repeat(44); // 48 characters
        assertTrue(PasswordValidator.isValidPassword(pwd));
    }

    @Test
    public void testTooLong() {
        String pwd = "T1a!" + "a".repeat(45); // 49 characters
        assertFalse(PasswordValidator.isValidPassword(pwd));
    }

    @Test
    public void testExactlyOneEach() {
        assertTrue(PasswordValidator.isValidPassword("Aaaa1!!!")); // one of each required type
    }

    @Test
    public void testNullPassword() {
        assertFalse(PasswordValidator.isValidPassword(null)); // null input
    }
}
