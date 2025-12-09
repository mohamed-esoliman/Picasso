package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exp;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ExpToken;

/**
 * Tests for Exp function
 * 
 * @author Brenda Iradukunda
 */

class ExpTests {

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
    public void testExpEvaluation() {
        Exp myTree = new Exp(new X());

        assertEquals(new RGBColor(Math.exp(.4), Math.exp(.4), Math.exp(.4)), myTree.evaluate(.4, -1));
        assertEquals(new RGBColor(Math.exp(.999), Math.exp(.999), Math.exp(.999)), myTree.evaluate(.999, -1));
        assertEquals(new RGBColor(Math.exp(-.7), Math.exp(-.7), Math.exp(-.7)), myTree.evaluate(-.7, -1));

        for (int i = -1; i <= 1; i++) {
            assertEquals(new RGBColor(Math.exp(i), Math.exp(i), Math.exp(i)), myTree.evaluate(i, -i));
            assertEquals(new RGBColor(Math.exp(i), Math.exp(i), Math.exp(i)), myTree.evaluate(i, i));
        }

        double[] tests = { -.7, -.00001, .000001, .5 };

        for (double testVal : tests) {
            double expOfTestVal = Math.exp(testVal);
            assertEquals(new RGBColor(expOfTestVal, expOfTestVal, expOfTestVal), myTree.evaluate(testVal, -1));
            assertEquals(new RGBColor(expOfTestVal, expOfTestVal, expOfTestVal),
                    myTree.evaluate(testVal, testVal));
        }
    }

    @Test
    public void testParsing() {
        ExpressionTreeNode e = parser.makeExpression("exp(x)");
        assertEquals(new Exp(new X()), e);

        e = parser.makeExpression("exp(y)");
        assertEquals(new Exp(new Y()), e);
    }

    @Test
    public void testToString() {
        ExpressionTreeNode s = new Exp(new Y());
        assertEquals("Exp(y)", s.toString());
    }

    @Test
    public void testEquals() {
        ExpressionTreeNode a = new Exp(new X());
        ExpressionTreeNode a2 = new Exp(new X());
        ExpressionTreeNode b = new Exp(new Y());
        ExpressionTreeNode c = new Floor(new X());

        assertEquals(a, a);
        assertEquals(a2, a);
        assertNotEquals(a, b);
        assertNotEquals(a, c);
    }

    @Test
    public void testTokenize() {
        String expr = "exp(x)";
        List<Token> tokens = tokenizer.parseTokens(expr);

        assertEquals(new ExpToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testExpRangeValues() {
        Exp tree = new Exp(new X());

        for (double v = -5; v <= 5; v += 0.25) {
            double expected = Math.exp(v);
            assertEquals(new RGBColor(expected, expected, expected), tree.evaluate(v, v));
        }
    }
}
