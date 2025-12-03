package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Quote;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.tokens.QuoteToken;
import picasso.parser.tokens.Token;

/**
 * Tests for the Quote functionality
 * 
 * @author Mohamed Soliman
 */
class QuoteTests {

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
    public void testQuoteTokenCreation() {
        QuoteToken token = new QuoteToken("test.jpg");
        assertEquals("test.jpg", token.getValue());
        assertFalse(token.isConstant());
        assertFalse(token.isFunction());
    }

    @Test
    public void testQuoteTokenEquality() {
        QuoteToken token1 = new QuoteToken("image.jpg");
        QuoteToken token2 = new QuoteToken("image.jpg");
        QuoteToken token3 = new QuoteToken("other.jpg");

        assertEquals(token1, token2);
        assertNotEquals(token1, token3);
    }

    @Test
    public void testQuoteTokenToString() {
        QuoteToken token = new QuoteToken("foo.jpg");
        assertEquals("Quote Token: foo.jpg", token.toString());
    }

    @Test
    public void testQuoteExpressionCreation() {
        Quote quote = new Quote("test.jpg");
        assertEquals("test.jpg", quote.getValue());
    }

    @Test
    public void testQuoteExpressionEvaluate() {
        Quote quote = new Quote("test.jpg");
        RGBColor result = quote.evaluate(0.5, 0.5);

        // We decided to make the evaluation of a Quote expression return black as a
        // default value
        assertEquals(RGBColor.COLOR_MIN, result.getRed());
        assertEquals(RGBColor.COLOR_MIN, result.getGreen());
        assertEquals(RGBColor.COLOR_MIN, result.getBlue());
    }

    @Test
    public void testQuoteExpressionToString() {
        Quote quote = new Quote("foo.jpg");
        assertEquals("Quote: foo.jpg", quote.toString());
    }

    @Test
    public void testQuoteExpressionTree() {
        ExpressionTreeNode e = parser.makeExpression("\"foo.jpg\"");

        assertNotNull(e);
        assertTrue(e instanceof Quote);
        assertEquals(new Quote("foo.jpg"), e);
    }

    @Test
    public void testTokenizeQuotedString() {
        String expression = "\"foo.jpg\"";
        List<Token> tokens = tokenizer.parseTokens(expression);

        assertEquals(1, tokens.size());
        assertEquals(new QuoteToken("foo.jpg"), tokens.get(0));
    }
}
