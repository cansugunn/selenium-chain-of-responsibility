package util;

import org.junit.Test;
import testing.project.bot.decathlon.statictests.utils.PhysicalAttributesValidator;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;


public class PhysicalAttributesValidatorTest {

    // Boundary - Height
    @Test
    public void testHeightLowerBoundaryExtended() {
        assertFalse(PhysicalAttributesValidator.isValidHeight(79)); // below lower limit
        assertTrue(PhysicalAttributesValidator.isValidHeight(80));  // lower limit
        assertTrue(PhysicalAttributesValidator.isValidHeight(81));  // above lower limit
    }

    @Test
    public void testHeightUpperBoundaryExtended() {
        assertTrue(PhysicalAttributesValidator.isValidHeight(254)); // below upper limit
        assertTrue(PhysicalAttributesValidator.isValidHeight(255)); // upper limit
        assertFalse(PhysicalAttributesValidator.isValidHeight(256)); // above upper limit
    }

    // Equivalence - Height
    @Test
    public void testValidHeights() {
        assertTrue(PhysicalAttributesValidator.isValidHeight(100));
        assertTrue(PhysicalAttributesValidator.isValidHeight(180));
        assertTrue(PhysicalAttributesValidator.isValidHeight(240));
    }

    @Test
    public void testInvalidHeights() {
        assertFalse(PhysicalAttributesValidator.isValidHeight(0));
        assertFalse(PhysicalAttributesValidator.isValidHeight(-10));
        assertFalse(PhysicalAttributesValidator.isValidHeight(999));
    }

    // Boundary - Weight
    @Test
    public void testWeightLowerBoundaryExtended() {
        assertFalse(PhysicalAttributesValidator.isValidWeight(19)); // below lower limit
        assertTrue(PhysicalAttributesValidator.isValidWeight(20));  // lower limit
        assertTrue(PhysicalAttributesValidator.isValidWeight(21));  // above lower limit
    }

    @Test
    public void testWeightUpperBoundaryExtended() {
        assertTrue(PhysicalAttributesValidator.isValidWeight(299)); // below upper limit
        assertTrue(PhysicalAttributesValidator.isValidWeight(300)); // upper limit
        assertFalse(PhysicalAttributesValidator.isValidWeight(301)); // above upper limit
    }

    // Equivalence - Weight
    @Test
    public void testValidWeights() {
        assertTrue(PhysicalAttributesValidator.isValidWeight(60));
        assertTrue(PhysicalAttributesValidator.isValidWeight(150));
        assertTrue(PhysicalAttributesValidator.isValidWeight(290));
    }

    @Test
    public void testInvalidWeights() {
        assertFalse(PhysicalAttributesValidator.isValidWeight(0));
        assertFalse(PhysicalAttributesValidator.isValidWeight(-50));
        assertFalse(PhysicalAttributesValidator.isValidWeight(500));
    }
}

