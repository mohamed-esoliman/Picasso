package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Sine;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.SineToken;

/**
 * Tests for Sine function
 * 
 * @author Brenda Iradukunda
 */

class SineTests {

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
    public void testSineEvaluation() {
        Sine myTree = new Sine(new X());

        assertEquals(new RGBColor(Math.sin(.4), Math.sin(.4), Math.sin(.4)), myTree.evaluate(.4, -1));
        assertEquals(new RGBColor(Math.sin(.999), Math.sin(.999), Math.sin(.999)), myTree.evaluate(.999, -1));
        assertEquals(new RGBColor(Math.sin(-.7), Math.sin(-.7), Math.sin(-.7)), myTree.evaluate(-.7, -1));

        for (int i = -1; i <= 1; i++) {
            assertEquals(new RGBColor(Math.sin(i), Math.sin(i), Math.sin(i)), myTree.evaluate(i, -i));
            assertEquals(new RGBColor(Math.sin(i), Math.sin(i), Math.sin(i)), myTree.evaluate(i, i));
        }

        double[] tests = { -.7, -.00001, .000001, .5 };

        for (double testVal : tests) {
            double sineOfTestVal = Math.sin(testVal);
            assertEquals(new RGBColor(sineOfTestVal, sineOfTestVal, sineOfTestVal), myTree.evaluate(testVal, -1));
            assertEquals(new RGBColor(sineOfTestVal, sineOfTestVal, sineOfTestVal),
                    myTree.evaluate(testVal, testVal));
        }
    }

    @Test
    public void testParsing() {
        ExpressionTreeNode e = parser.makeExpression("sin(x)");
        assertEquals(new Sine(new X()), e);

        e = parser.makeExpression("sin(y)");
        assertEquals(new Sine(new Y()), e);
    }

    @Test
    public void testToString() {
        ExpressionTreeNode s = new Sine(new Y());
        assertEquals("Sin(y)", s.toString());
    }

    @Test
    public void testEquals() {
        ExpressionTreeNode a = new Sine(new X());
        ExpressionTreeNode a2 = new Sine(new X());
        ExpressionTreeNode b = new Sine(new Y());
        ExpressionTreeNode c = new Floor(new X());

        assertEquals(a, a);
        assertEquals(a2, a);
        assertNotEquals(a, b);
        assertNotEquals(a, c);
    }

    @Test
    public void testTokenize() {
        String expr = "sin(x)";
        List<Token> tokens = tokenizer.parseTokens(expr);

        assertEquals(new SineToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testSineRangeValues() {
        Sine tree = new Sine(new X());

        for (double v = -5; v <= 5; v += 0.25) {
            double expected = Math.sin(v);
            assertEquals(new RGBColor(expected, expected, expected), tree.evaluate(v, v));
        }
    }
}
