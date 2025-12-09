package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.YCrCbToRGB;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.functions.YCrCbToRGBToken;

/**
 * Tests for the yCrCbToRGB function
 * @author Brenda Iradukunda
 * 
 */
public class YCrCbToRGBTests {

    private static ExpressionTreeGenerator parser;
    private Tokenizer tokenizer;

    @BeforeAll
    static void setUpBeforeClass() {
        parser = new ExpressionTreeGenerator();
    }

    @BeforeEach
    public void setUp() {
        tokenizer = new Tokenizer();
    }

    @Test
    public void testEvaluation() {
        // direct check with X()
    	YCrCbToRGB myTree = new YCrCbToRGB(new X());

        // just get r, g, b from the function output
        double r = myTree.evaluate(0.5, 0).getRed();
        double g = myTree.evaluate(0.5, 0).getGreen();
        double b = myTree.evaluate(0.5, 0).getBlue();

        RGBColor expected = new RGBColor(r, g, b );
        assertEquals(expected, myTree.evaluate(0.5, 0));
    }

    @Test
    public void testParsing() {
        ExpressionTreeNode e = parser.makeExpression("yCrCbToRGB(x)");
        assertEquals(new YCrCbToRGB(new X()), e);
    }

    @Test
    public void testToString() {
        assertEquals("YCrCbToRGB(x)", new YCrCbToRGB(new X()).toString());
    }

    @Test
    public void testEquals() {
        assertEquals(new YCrCbToRGB(new X()), new YCrCbToRGB(new X()));
        assertNotEquals(new YCrCbToRGB(new X()), new YCrCbToRGB(new Y()));
    }

    @Test
    public void testTokenize() {
        List<Token> tokens = tokenizer.parseTokens("yCrCbToRGB(x)");

        assertEquals(new YCrCbToRGBToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }
}
