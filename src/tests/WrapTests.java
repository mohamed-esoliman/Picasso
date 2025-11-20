package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Y;
import picasso.parser.language.expressions.Wrap;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Floor;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.WrapToken;

/**
 * Tests for the wrap unary function
 * 
 * @author Mohamed Soliman
 * 
 */
class WrapTests {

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
    public void testToString() {
        Wrap wrap = new Wrap(new X());
        assertEquals("Wrap(x)", wrap.toString());
    }

    @Test
    public void testWrapEvaluationWrapsValues() {
        Wrap wrap = new Wrap(new RGBColor(1.8, 0, -2.5));

        RGBColor expected = new RGBColor(-0.2, 0, -0.5);
        assertEquals(expected, wrap.evaluate(0, 0));
    }

    @Test
    public void testWrapEvaluationMultipleCycles() {
        Wrap wrap = new Wrap(new RGBColor(-5.2, 3.7, 0.5));
        RGBColor expected = new RGBColor(0.8, -0.3, 0.5);
        assertEquals(expected, wrap.evaluate(0, 0));
    }

    @Test
    public void wrapFunctionExpressionTree() {
        ExpressionTreeNode e = parser.makeExpression("wrap( x )");
        assertEquals(new Wrap(new X()), e);
    }

    @Test
    public void testTokenizeWrapFunction() {
        List<Token> tokens = tokenizer.parseTokens("wrap(x)");
        assertEquals(new WrapToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new IdentifierToken("x"), tokens.get(2));
        assertEquals(new RightParenToken(), tokens.get(3));
    }

    @Test
    public void testEquals() {
        Wrap wrap = new Wrap(new X());
        Wrap wrapSame = new Wrap(new X());
        Wrap wrapDifferent = new Wrap(new Y());
        assertEquals(wrap, wrap);
        assertEquals(wrapSame, wrap);
        assertNotEquals(wrap, wrapDifferent);

        Floor floor = new Floor(new X());
        assertNotEquals(wrap, floor);
    }
}