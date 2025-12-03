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
import picasso.parser.tokens.functions.ImageClipToken;

/**
 * Tests for the imageClip function
 * 
 * @author Mohamed Soliman
 */
class ImageClipTests {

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
    public void testImageClipToString() {
        Quote quote = new Quote("foo.jpg");
        Image image = new Image(quote);
        ImageClip imageClip = new ImageClip(image, new X(), new Y());

        assertEquals("ImageClip(\"foo.jpg\", x, y)", imageClip.toString());
    }

    @Test
    public void testImageClipEvaluation() {
        Quote quote = new Quote("foo.jpg");
        Image image = new Image(quote);
        ImageClip imageClip = new ImageClip(image, new X(), new Y());

        RGBColor result = imageClip.evaluate(0.0, 0.0);

        // Result should be a valid RGB color
        assertNotNull(result);
        assertTrue(result.getRed() >= -1.0 && result.getRed() <= 1.0);
        assertTrue(result.getGreen() >= -1.0 && result.getGreen() <= 1.0);
        assertTrue(result.getBlue() >= -1.0 && result.getBlue() <= 1.0);
    }

    @Test
    public void testImageClipExpressionTree() {
        ExpressionTreeNode expression = parser.makeExpression("imageClip(\"foo.jpg\", x, y)");

        assertNotNull(expression);
        assertTrue(expression instanceof ImageClip);
    }

    @Test
    public void testImageClipEquals() {
        Quote quote1 = new Quote("foo.jpg");
        Image image1 = new Image(quote1);
        ImageClip imageClip1 = new ImageClip(image1, new X(), new Y());

        Quote quote2 = new Quote("foo.jpg");
        Image image2 = new Image(quote2);
        ImageClip imageClip2 = new ImageClip(image2, new X(), new Y());

        Quote quote3 = new Quote("Mirror.png");
        Image image3 = new Image(quote3);
        ImageClip imageClip3 = new ImageClip(image3, new X(), new Y());

        assertEquals(imageClip1, imageClip1);
        assertEquals(imageClip1, imageClip2);
        assertNotEquals(imageClip1, imageClip3);

        ImageWrap imageWrap = new ImageWrap(image1, new X(), new Y());
        assertNotEquals(imageClip1, imageWrap);
    }

    @Test
    public void testTokenizeImageClipExpression() {
        String expression = "imageClip(\"foo.jpg\", x, y)";
        List<Token> tokens = tokenizer.parseTokens(expression);

        assertEquals(new ImageClipToken(), tokens.get(0));
        assertEquals(new LeftParenToken(), tokens.get(1));
        assertEquals(new QuoteToken("foo.jpg"), tokens.get(2));
        assertEquals(new CommaToken(), tokens.get(3));
        assertEquals(new IdentifierToken("x"), tokens.get(4));
        assertEquals(new CommaToken(), tokens.get(5));
        assertEquals(new IdentifierToken("y"), tokens.get(6));
        assertEquals(new RightParenToken(), tokens.get(7));
    }
}
