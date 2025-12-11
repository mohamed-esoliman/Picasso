package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RandomPicasso;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.RandomToken;

/**
 * Tests for the random() function.
 * 
 * @author Mohamed Soliman
 */
class RandomFunctionTests {

    private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        parser = new ExpressionTreeGenerator();
    }

    @BeforeEach
    public void setUp() throws Exception {
        tokenizer = new Tokenizer();
    }

    @Test
    public void testRandomPicassoCreation() {
        RandomPicasso random = new RandomPicasso();
        assertNotNull(random);
        assertNotNull(random.getColor());
    }

    @Test
    public void testRandomColorInValidRange() {
        RandomPicasso random = new RandomPicasso();
        RGBColor color = random.getColor();

        assertTrue(color.getRed() >= -1.0 && color.getRed() <= 1.0,
                "Red should be in range [-1, 1]");
        assertTrue(color.getGreen() >= -1.0 && color.getGreen() <= 1.0,
                "Green should be in range [-1, 1]");
        assertTrue(color.getBlue() >= -1.0 && color.getBlue() <= 1.0,
                "Blue should be in range [-1, 1]");
    }

    @Test
    public void testRandomEvaluationReturnsSameColor() {
        RandomPicasso random = new RandomPicasso();
        
        // The same random instance should return the same color for all coordinates
        RGBColor color1 = random.evaluate(0, 0);
        RGBColor color2 = random.evaluate(0.5, 0.5);
        RGBColor color3 = random.evaluate(-1, 1);
        RGBColor color4 = random.evaluate(1, -1);

        assertEquals(color1, color2);
        assertEquals(color2, color3);
        assertEquals(color3, color4);
    }

    @Test
    public void testDifferentRandomInstancesProduceDifferentColors() {
        // Create multiple random instances - they should usually have different colors
        // Note: There's a tiny chance they could be the same, so we test multiple
        boolean foundDifferent = false;
        RandomPicasso first = new RandomPicasso();
        
        for (int i = 0; i < 10 && !foundDifferent; i++) {
            RandomPicasso other = new RandomPicasso();
            if (!first.getColor().equals(other.getColor())) {
                foundDifferent = true;
            }
        }
        
        assertTrue(foundDifferent, "Different random instances should produce different colors");
    }

    @Test
    public void testRandomParsing() {
        ExpressionTreeNode e = parser.makeExpression("random()");
        
        assertNotNull(e);
        assertTrue(e instanceof RandomPicasso);
    }

    @Test
    public void testRandomInComplexExpression() {
        // random() can be used in complex expressions
        ExpressionTreeNode e = parser.makeExpression("random() + x");
        assertNotNull(e);
        
        e = parser.makeExpression("sin(random())");
        assertNotNull(e);
    }

    @Test
    public void testTokenizeRandom() {
        String expression = "random()";
        List<Token> tokens = tokenizer.parseTokens(expression);

        assertEquals(3, tokens.size());
        assertEquals(new RandomToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new RightParenToken(), tokens.get(2));
    }

    @Test
    public void testSignEvaluateRange() {
        RandomPicasso random = new RandomPicasso();
        
        // Test multiple times that sign is either -1 or 1
        for (int i = 0; i < 100; i++) {
            int sign = random.signEvaluate();
            assertTrue(sign == -1 || sign == 1, 
                    "Sign should be either -1 or 1, got: " + sign);
        }
    }

    @Test
    public void testColorEvaluateRange() {
        RandomPicasso random = new RandomPicasso();
        
        for (int i = 0; i < 20; i++) {
            RGBColor color = random.colorEvaluate();
            assertTrue(color.getRed() >= -1.0 && color.getRed() <= 1.0);
            assertTrue(color.getGreen() >= -1.0 && color.getGreen() <= 1.0);
            assertTrue(color.getBlue() >= -1.0 && color.getBlue() <= 1.0);
        }
    }
}

