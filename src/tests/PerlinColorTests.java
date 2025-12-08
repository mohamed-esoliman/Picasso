package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinColor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.PerlinColorToken;

/**
 * Tests for the perlinColor function
 * 
 * @author Mohamed Soliman
 */
class PerlinColorTests {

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
    public void testPerlinColorToString() {
        PerlinColor perlinColor = new PerlinColor(new X(), new Y());
        assertEquals("perlinColor(x, y)", perlinColor.toString());
    }

    @Test
    public void testPerlinColorEvaluation() {
        PerlinColor perlinColor = new PerlinColor(new X(), new Y());

        RGBColor result = perlinColor.evaluate(0.0, 0.0);

        // Result should be a valid RGB color
        assertNotNull(result);
        assertTrue(result.getRed() >= -1.0 && result.getRed() <= 1.0);
        assertTrue(result.getGreen() >= -1.0 && result.getGreen() <= 1.0);
        assertTrue(result.getBlue() >= -1.0 && result.getBlue() <= 1.0);
    }

    @Test
    public void testPerlinColorExpressionTree() {
        ExpressionTreeNode expression = parser.makeExpression("perlinColor(x, y)");

        assertNotNull(expression);
        assertTrue(expression instanceof PerlinColor);
    }

    @Test
    public void testPerlinColorEquals() {
        PerlinColor perlinColor1 = new PerlinColor(new X(), new Y());
        PerlinColor perlinColor2 = new PerlinColor(new X(), new Y());
        PerlinColor perlinColor3 = new PerlinColor(new Y(), new X());

        assertEquals(perlinColor1, perlinColor1);
        assertEquals(perlinColor1, perlinColor2);
        assertNotEquals(perlinColor1, perlinColor3);
    }

    @Test
    public void testTokenizePerlinColorExpression() {
        String expression = "perlinColor(x, y)";
        List<Token> tokens = tokenizer.parseTokens(expression);

        assertEquals(new PerlinColorToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new CommaToken(), tokens.get(3));
        assertEquals(new IdentifierToken("y"), tokens.get(4));
        assertEquals(new RightParenToken(), tokens.get(5));
    }
}