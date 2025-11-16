package util;

import org.junit.Test;
import testing.project.bot.decathlon.statictests.utils.RegistrationValidator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class RegistrationValidatorTest {
    @Test
    public void testValidEmailAndPassword() {
        assertTrue(RegistrationValidator.canRegister("user@gmail.com", "Test123!"));
    }

    @Test
    public void testInvalidEmailValidPassword() {
        assertFalse(RegistrationValidator.canRegister("usergmail.com", "Test123!")); // missing '@'
        assertFalse(RegistrationValidator.canRegister("user@site.xyz", "Test123!")); // invalid extension
    }

    @Test
    public void testValidEmailInvalidPassword() {
        assertFalse(RegistrationValidator.canRegister("user@gmail.com", "test123")); // no uppercase, no special char
        assertFalse(RegistrationValidator.canRegister("user@gmail.com", "TEST1234")); // no lowercase, no special char
    }

    @Test
    public void testInvalidEmailAndPassword() {
        assertFalse(RegistrationValidator.canRegister("user.com", "abc")); // both invalid
    }

    @Test
    public void testNullInputs() {
        assertFalse(RegistrationValidator.canRegister(null, "Test123!"));
        assertFalse(RegistrationValidator.canRegister("user@gmail.com", null));
    }

}