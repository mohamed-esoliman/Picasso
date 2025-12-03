package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.ImageClip;
import picasso.parser.language.expressions.ImageWrap;
import picasso.parser.language.expressions.Quote;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.QuoteToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ImageWrapToken;

/**
 * Tests for the imageWrap function
 * 
 * @author Mohamed Soliman
 */
class ImageWrapTests {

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
    public void testImageWrapToString() {
        Quote quote = new Quote("foo.jpg");
        Image image = new Image(quote);
        ImageWrap imageWrap = new ImageWrap(image, new X(), new Y());

        assertEquals("ImageWrap(\"foo.jpg\", x, y)", imageWrap.toString());
    }

    @Test
    public void testImageWrapEvaluation() {
        Quote quote = new Quote("foo.jpg");
        Image image = new Image(quote);
        ImageWrap imageWrap = new ImageWrap(image, new X(), new Y());

        RGBColor result = imageWrap.evaluate(0.0, 0.0);

        // Result should be a valid RGB color
        assertNotNull(result);
        assertTrue(result.getRed() >= -1.0 && result.getRed() <= 1.0);
        assertTrue(result.getGreen() >= -1.0 && result.getGreen() <= 1.0);
        assertTrue(result.getBlue() >= -1.0 && result.getBlue() <= 1.0);
    }

    @Test
    public void testImageWrapExpressionTree() {
        ExpressionTreeNode expression = parser.makeExpression("imageWrap(\"foo.jpg\", x, y)");

        assertNotNull(expression);
        assertTrue(expression instanceof ImageWrap);
    }

    @Test
    public void testImageWrapEquals() {
        Quote quote1 = new Quote("foo.jpg");
        Image image1 = new Image(quote1);
        ImageWrap imageWrap1 = new ImageWrap(image1, new X(), new Y());

        Quote quote2 = new Quote("foo.jpg");
        Image image2 = new Image(quote2);
        ImageWrap imageWrap2 = new ImageWrap(image2, new X(), new Y());

        Quote quote3 = new Quote("Mirror.png");
        Image image3 = new Image(quote3);
        ImageWrap imageWrap3 = new ImageWrap(image3, new X(), new Y());

        assertEquals(imageWrap1, imageWrap1);
        assertEquals(imageWrap1, imageWrap2);
        assertNotEquals(imageWrap1, imageWrap3);

        ImageClip imageClip = new ImageClip(image1, new X(), new Y());
        assertNotEquals(imageWrap1, imageClip);
    }

    @Test
    public void testTokenizeImageWrapExpression() {
        String expression = "imageWrap(\"foo.jpg\", x, y)";
        List<Token> tokens = tokenizer.parseTokens(expression);

        assertEquals(new ImageWrapToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new QuoteToken("foo.jpg"), tokens.get(2));
        assertEquals(new CommaToken(), tokens.get(3));
        assertEquals(new IdentifierToken("x"), tokens.get(4));
        assertEquals(new CommaToken(), tokens.get(5));
        assertEquals(new IdentifierToken("y"), tokens.get(6));
        assertEquals(new RightParenToken(), tokens.get(7));
    }
}
