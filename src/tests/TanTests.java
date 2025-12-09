package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Tan;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.TanToken;

/**
 * Tests for Tan function
 * 
 * @author Brenda Iradukunda
 */

class TanTests {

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
    public void testTangentEvaluation() {
        Tan myTree = new Tan(new X());

        assertEquals(new RGBColor(Math.tan(.4), Math.tan(.4), Math.tan(.4)), myTree.evaluate(.4, -1));
        assertEquals(new RGBColor(Math.tan(.999), Math.tan(.999), Math.tan(.999)), myTree.evaluate(.999, -1));
        assertEquals(new RGBColor(Math.tan(-.7), Math.tan(-.7), Math.tan(-.7)), myTree.evaluate(-.7, -1));

        for (int i = -1; i <= 1; i++) {
            assertEquals(new RGBColor(Math.tan(i), Math.tan(i), Math.tan(i)), myTree.evaluate(i, -i));
            assertEquals(new RGBColor(Math.tan(i), Math.tan(i), Math.tan(i)), myTree.evaluate(i, i));
        }

        double[] tests = { -.7, -.00001, .000001, .5 };

        for (double testVal : tests) {
            double tangentOfTestVal = Math.tan(testVal);
            assertEquals(new RGBColor(tangentOfTestVal, tangentOfTestVal, tangentOfTestVal), myTree.evaluate(testVal, -1));
            assertEquals(new RGBColor(tangentOfTestVal, tangentOfTestVal, tangentOfTestVal),
                    myTree.evaluate(testVal, testVal));
        }
    }

    @Test
    public void testParsing() {
        ExpressionTreeNode e = parser.makeExpression("tan(x)");
        assertEquals(new Tan(new X()), e);

        e = parser.makeExpression("tan(y)");
        assertEquals(new Tan(new Y()), e);
    }

    @Test
    public void testToString() {
        ExpressionTreeNode s = new Tan(new Y());
        assertEquals("Tan(y)", s.toString());
    }

    @Test
    public void testEquals() {
        ExpressionTreeNode a = new Tan(new X());
        ExpressionTreeNode a2 = new Tan(new X());
        ExpressionTreeNode b = new Tan(new Y());
        ExpressionTreeNode c = new Floor(new X());

        assertEquals(a, a);
        assertEquals(a2, a);
        assertNotEquals(a, b);
        assertNotEquals(a, c);
    }

    @Test
    public void testTokenize() {
        String expr = "tan(x)";
        List<Token> tokens = tokenizer.parseTokens(expr);

        assertEquals(new TanToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testSineRangeValues() {
        Tan tree = new Tan(new X());

        for (double v = -5; v <= 5; v += 0.25) {
            double expected = Math.tan(v);
            assertEquals(new RGBColor(expected, expected, expected), tree.evaluate(v, v));
        }
    }
}
