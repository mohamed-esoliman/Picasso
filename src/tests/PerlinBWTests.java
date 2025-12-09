package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinBW;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.PerlinBWToken;

/**
 * Tests for the perlinBW function
 * 
 * @author Mohamed Soliman
 */
class PerlinBWTests {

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
    public void testPerlinBWToString() {
        PerlinBW perlinBW = new PerlinBW(new X(), new Y());
        assertEquals("PerlinBW(x, y)", perlinBW.toString());
    }

    @Test
    public void testPerlinBWEvaluation() {
        PerlinBW perlinBW = new PerlinBW(new X(), new Y());

        RGBColor result = perlinBW.evaluate(0.0, 0.0);

        // Result should be a valid RGB color
        assertNotNull(result);
        assertTrue(result.getRed() >= -1.0 && result.getRed() <= 1.0);
        assertTrue(result.getGreen() >= -1.0 && result.getGreen() <= 1.0);
        assertTrue(result.getBlue() >= -1.0 && result.getBlue() <= 1.0);
    }

    @Test
    public void testPerlinBWExpressionTree() {
        ExpressionTreeNode expression = parser.makeExpression("perlinBW(x, y)");

        assertNotNull(expression);
        assertTrue(expression instanceof PerlinBW);
    }

    @Test
    public void testPerlinBWEquals() {
        PerlinBW perlinBW1 = new PerlinBW(new X(), new Y());
        PerlinBW perlinBW2 = new PerlinBW(new X(), new Y());
        PerlinBW perlinBW3 = new PerlinBW(new Y(), new X());

        assertEquals(perlinBW1, perlinBW1);
        assertEquals(perlinBW1, perlinBW2);
        assertNotEquals(perlinBW1, perlinBW3);
    }

    @Test
    public void testTokenizePerlinBWExpression() {
        String expression = "perlinBW(x, y)";
        List<Token> tokens = tokenizer.parseTokens(expression);

        assertEquals(new PerlinBWToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new CommaToken(), tokens.get(3));
        assertEquals(new IdentifierToken("y"), tokens.get(4));
        assertEquals(new RightParenToken(), tokens.get(5));
    }
}
