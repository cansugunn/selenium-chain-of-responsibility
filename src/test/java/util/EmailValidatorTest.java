package util;

import org.junit.Test;
import testing.project.bot.decathlon.statictests.utils.EmailValidator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class EmailValidatorTest {

    @Test
    public void testValidEmails() {
        assertTrue(EmailValidator.isValidEmail("test@gmail.com"));
        assertTrue(EmailValidator.isValidEmail("user.name123@domain.net"));
        assertTrue(EmailValidator.isValidEmail("admin@university.edu"));
        assertTrue(EmailValidator.isValidEmail("gov@example.gov"));
        assertTrue(EmailValidator.isValidEmail("person@company.org"));
    }

    @Test
    public void testInvalidEmails_MissingAt() {
        assertFalse(EmailValidator.isValidEmail("usergmail.com")); // missing '@'
    }

    @Test
    public void testInvalidEmails_MultipleAt() {
        assertFalse(EmailValidator.isValidEmail("user@@gmail.com")); // multiple '@'
    }

    @Test
    public void testInvalidEmails_NoDotAfterAt() {
        assertFalse(EmailValidator.isValidEmail("user@gmail")); // missing .com
        assertFalse(EmailValidator.isValidEmail("user@.com"));  // missing domain
    }

    @Test
    public void testInvalidEmails_InvalidExtension() {
        assertFalse(EmailValidator.isValidEmail("user@site.asd")); // extension not allowed
        assertFalse(EmailValidator.isValidEmail("user@site.cq")); // extension not allowed
    }

    @Test
    public void testInvalidEmails_BlankOrNull() {
        assertFalse(EmailValidator.isValidEmail("")); // empty string
        assertFalse(EmailValidator.isValidEmail(null)); // null
        assertFalse(EmailValidator.isValidEmail(" ")); // space only
    }

    @Test
    public void testInvalidEmails_Whitespace() {
        assertFalse(EmailValidator.isValidEmail("user name@gmail.com")); // space in the middle
        assertFalse(EmailValidator.isValidEmail(" user@gmail.com"));     // space at the beginning
        assertFalse(EmailValidator.isValidEmail("user@gmail.com "));     // space at the end
    }
}
