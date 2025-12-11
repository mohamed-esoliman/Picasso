package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.generator.RandomExpressionGenerator;
import picasso.generator.StringExpressionGenerator;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.PicassoUserException;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Tests for the RandomExpressionGenerator and StringExpressionGenerator classes
 * 
 * @author Mohamed Soliman
 */
class RandomExpressionGeneratorTests {

    private RandomExpressionGenerator generator;
    private ExpressionTreeGenerator parser;

    @BeforeEach
    void setUp() {
        // Use a specific seed so we can replicate results
        generator = new RandomExpressionGenerator(12345);
        parser = new ExpressionTreeGenerator();
    }

    // RandomExpressionGenerator Tests

    @Test
    void testGenerateNotNullOrEmpty() {
        String expression = generator.generate();
        assertNotNull(expression);
        assertFalse(expression.isEmpty());
    }

    @Test
    void testGenerateProducesValidExpression() {
        for (int i = 0; i < 20; i++) {
            generator = new RandomExpressionGenerator();
            String expression = generator.generate();

            ExpressionTreeNode tree = parser.makeExpression(expression);
            assertNotNull(tree);
        }
    }

    @Test
    void testGeneratedExpressionCanBeEvaluated() {
        for (int i = 0; i < 5; i++) {
            generator = new RandomExpressionGenerator();
            String expression = generator.generate();
            ExpressionTreeNode tree = parser.makeExpression(expression);

            assertNotNull(tree);
            assertDoesNotThrow(() -> tree.evaluate(0, 0));
        }
    }

    @Test
    void testSameSeedProducesSameExpression() {

        RandomExpressionGenerator gen1 = new RandomExpressionGenerator(12345);
        RandomExpressionGenerator gen2 = new RandomExpressionGenerator(12345);

        String expr1 = gen1.generate();
        String expr2 = gen2.generate();

        assertEquals(expr1, expr2);
    }

    @Test
    void testDifferentSeedsProduceDifferentExpressions() {
        RandomExpressionGenerator gen1 = new RandomExpressionGenerator(1);
        RandomExpressionGenerator gen2 = new RandomExpressionGenerator(10);

        String expr1 = gen1.generate();
        String expr2 = gen2.generate();

        assertNotEquals(expr1, expr2);
    }

    @Test
    void testAllowRandomFalseExcludesRandom() {
        RandomExpressionGenerator generator = new RandomExpressionGenerator(12345, false);

        for (int i = 0; i < 20; i++) {
            String expression = generator.generate();
            assertFalse(expression.contains("random()"));
        }
    }

    // StringExpressionGenerator Tests

    @Test
    void testStringGeneratorNotNullOrEmpty() {
        StringExpressionGenerator strGen = new StringExpressionGenerator();
        String expression = strGen.generate("Test Input");
        assertNotNull(expression);
        assertFalse(expression.isEmpty());
    }

    @Test
    void testStringGeneratorSameInputSameOutput() {
        StringExpressionGenerator strGen1 = new StringExpressionGenerator();
        StringExpressionGenerator strGen2 = new StringExpressionGenerator();

        String expr1 = strGen1.generate("Mohamed");
        String expr2 = strGen2.generate("Mohamed");

        assertEquals(expr1, expr2);
    }

    @Test
    void testStringGeneratorDifferentInputDifferentOutput() {
        StringExpressionGenerator strGen = new StringExpressionGenerator();

        String expr1 = strGen.generate("Hello");
        String expr2 = strGen.generate("World");

        assertNotEquals(expr1, expr2);
    }

    @Test
    void testStringGeneratorNullOrEmptyInputThrowsException() {
        StringExpressionGenerator strGen = new StringExpressionGenerator();
        assertThrows(PicassoUserException.class, () -> strGen.generate(null));
        assertThrows(PicassoUserException.class, () -> strGen.generate(""));
        assertThrows(PicassoUserException.class, () -> strGen.generate("   "));
    }

    @Test
    void testStringGeneratorProducesValidExpression() {
        StringExpressionGenerator strGen = new StringExpressionGenerator();
        String expression = strGen.generate("TestInput");

        ExpressionTreeNode tree = parser.makeExpression(expression);

        assertNotNull(tree);
        assertDoesNotThrow(() -> tree.evaluate(0, 0));
    }

    @Test
    void testStringGeneratorNeverContainsRandom() {
        StringExpressionGenerator strGen = new StringExpressionGenerator();

        String[] inputs = { "Mohamed", "Picasso", "Art", "Creative", "Expression", "Image", "Color" };

        for (String input : inputs) {
            String expression = strGen.generate(input);
            assertFalse(expression.contains("random()"));
        }
    }

}