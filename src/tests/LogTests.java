package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Log;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.LogToken;

/**
 * Tests for Log function
 * 
 * @author Brenda Iradukunda
 */

class LogTests {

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
    public void testLogEvaluation() {
        Log myTree = new Log(new X());
        
        // some straightforward tests
        assertEquals(new RGBColor(Math.log(.4), Math.log(.4), Math.log(.4)), myTree.evaluate(.4, -1));
        assertEquals(new RGBColor(Math.log(.999), Math.log(.999), Math.log(.999)), myTree.evaluate(.999, -1));
        
        // test that the log uses the absolute value
        assertEquals(new RGBColor(Math.log(.7), Math.log(.7), Math.log(.7)), myTree.evaluate(-.7, -1));
        assertEquals(new RGBColor(Math.log(.7), Math.log(.7), Math.log(.7)), myTree.evaluate(.7, -1));
        

        // test the ints; remember that y's value doesn't matter
        for (int i = -1; i <= 1; i++) {
        	if (i <= 0) continue;
            assertEquals(new RGBColor(Math.log(i), Math.log(i), Math.log(i)), myTree.evaluate(i, -i));
            assertEquals(new RGBColor(Math.log(i), Math.log(i), Math.log(i)), myTree.evaluate(i, i));
        }

        double[] tests = { -.7, -.00001, .000001, .5 };

        for (double testVal : tests) {
            double logOfTestVal = Math.log(Math.abs(testVal));
            assertEquals(new RGBColor(logOfTestVal, logOfTestVal, logOfTestVal), myTree.evaluate(testVal, -1));
            assertEquals(new RGBColor(logOfTestVal, logOfTestVal, logOfTestVal),
                    myTree.evaluate(testVal, testVal));
        }
    }
    
      
    @Test
    public void testParsing() {
        ExpressionTreeNode e = parser.makeExpression("log(x)");
        assertEquals(new Log(new X()), e);

        e = parser.makeExpression("log(y)");
        assertEquals(new Log(new Y()), e);
    }

    @Test
    public void testToString() {
        ExpressionTreeNode s = new Log(new Y());
        assertEquals("Log(y)", s.toString());
    }

    @Test
    public void testEquals() {
        ExpressionTreeNode a = new Log(new X());
        ExpressionTreeNode a2 = new Log(new X());
        ExpressionTreeNode b = new Log(new Y());
        ExpressionTreeNode c = new Floor(new X());

        assertEquals(a, a);
        assertEquals(a2, a);
        assertNotEquals(a, b);
        assertNotEquals(a, c);
    }

    @Test
    public void testTokenize() {
        String expr = "log(x)";
        List<Token> tokens = tokenizer.parseTokens(expr);

        assertEquals(new LogToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testLogRangeValues() {
        Log tree = new Log(new X());

        for (double v = -5; v <= 5; v += 0.5) {
            double expected = Math.log(v);
            
            // Skip undefined or infinity log values
            if (Double.isNaN(expected) || Double.isInfinite(expected)) {
                continue;
            }
            
            assertEquals(new RGBColor(expected, expected, expected), tree.evaluate(v, v));
        }
    }
}



















































