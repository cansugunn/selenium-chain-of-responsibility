package util;

import org.junit.Test;
import testing.project.bot.decathlon.statictests.utils.CartQuantityHandler;

import static org.junit.Assert.assertEquals;


public class CartQuantityHandlerTest {

    //Equivalence Partitioning

    // Valid values between 1 and 25
    @Test
    public void testValidQuantities() {
        assertEquals(1, CartQuantityHandler.handleQuantityInput("1", 5));
        assertEquals(10, CartQuantityHandler.handleQuantityInput("10", 5));
        assertEquals(25, CartQuantityHandler.handleQuantityInput("25", 5));
    }

    // Input is 0 → return previous value
    @Test
    public void testQuantityZero() {
        assertEquals(4, CartQuantityHandler.handleQuantityInput("0", 4));
    }

    // Negative number → return previous value
    @Test
    public void testNegativeQuantity() {
        assertEquals(3, CartQuantityHandler.handleQuantityInput("-3", 3));
    }

    // Above 25 → system sets to 25
    @Test
    public void testAboveMaxQuantity() {
        assertEquals(25, CartQuantityHandler.handleQuantityInput("30", 7));
        assertEquals(25, CartQuantityHandler.handleQuantityInput("100", 7));
    }

    // Non-numeric input → return previous value
    @Test
    public void testNonNumericInput() {
        assertEquals(5, CartQuantityHandler.handleQuantityInput("abc", 5));
        assertEquals(6, CartQuantityHandler.handleQuantityInput("!@#", 6));
    }

    // Boundary Value Analysis

    // Lower boundary
    @Test
    public void testLowerBoundary() {
        assertEquals(1, CartQuantityHandler.handleQuantityInput("1", 9));
    }

    // Just below lower boundary
    @Test
    public void testBelowLowerBoundary() {
        assertEquals(9, CartQuantityHandler.handleQuantityInput("0", 9));
    }

    @Test
    public void testNearLowerBoundary() {
        assertEquals(2, CartQuantityHandler.handleQuantityInput("2", 9));
    }

    @Test
    public void testNearUpperBoundary() {
        assertEquals(24, CartQuantityHandler.handleQuantityInput("24", 9));
    }

    // Upper boundary
    @Test
    public void testUpperBoundary() {
        assertEquals(25, CartQuantityHandler.handleQuantityInput("25", 9));
    }

    // Just above upper boundary
    @Test
    public void testAboveUpperBoundary() {
        assertEquals(25, CartQuantityHandler.handleQuantityInput("26", 9));
    }
}