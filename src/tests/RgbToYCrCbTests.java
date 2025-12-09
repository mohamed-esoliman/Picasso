package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RgbToYCrCb;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.functions.RgbToYCrCbToken;

/**
 * Tests for the RgbToYCrCb function
 * @author Brenda Iradukunda
 * 
 */
public class RgbToYCrCbTests {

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
        RgbToYCrCb myTree = new RgbToYCrCb(new X());

        // manually compute expected values 
        double r = (0.5 + 1) / 2.0;
        double g = r;
        double b = r;

        double y2 = 0.299*r + 0.587*g + 0.114*b;
        double u  = -0.14713*r - 0.28886*g + 0.436*b;
        double v  = 0.615*r - 0.51499*g - 0.10001*b;

        RGBColor expected = new RGBColor((y2*2)-1, (u*2)-1, (v*2)-1);
        assertEquals(expected, myTree.evaluate(0.5, 0));
    }

    @Test
    public void testParsing() {
        ExpressionTreeNode e = parser.makeExpression("rgbToYCrCb(x)");
        assertEquals(new RgbToYCrCb(new X()), e);
    }

    @Test
    public void testToString() {
        assertEquals("RgbToYCrCb(x)", new RgbToYCrCb(new X()).toString());
    }

    @Test
    public void testEquals() {
        assertEquals(new RgbToYCrCb(new X()), new RgbToYCrCb(new X()));
        assertNotEquals(new RgbToYCrCb(new X()), new RgbToYCrCb(new Y()));
    }

    @Test
    public void testTokenize() {
        List<Token> tokens = tokenizer.parseTokens("rgbToYCrCb(x)");

        assertEquals(new RgbToYCrCbToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }
}
