package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.PicassoUserException;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Image;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.tokens.ImageToken;
import picasso.parser.tokens.Token;

/**
 * Tests for image functionality
 * 
 * @author Mohamed Soliman
 */
class ImageTests {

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
    public void testImageTokenCreation() {
        ImageToken token = new ImageToken("test.jpg");
        assertEquals("test.jpg", token.getValue());
        assertFalse(token.isConstant());
        assertFalse(token.isFunction());
    }

    @Test
    public void testImageTokenEquality() {
        ImageToken token1 = new ImageToken("image.jpg");
        ImageToken token2 = new ImageToken("image.jpg");
        ImageToken token3 = new ImageToken("other.jpg");

        assertEquals(token1, token2);
        assertNotEquals(token1, token3);
    }

    @Test
    public void testImageTokenToString() {
        ImageToken token = new ImageToken("foo.jpg");
        assertEquals("Image Token: foo.jpg", token.toString());
    }

    @Test
    public void testImageCreation() {
        Image image = new Image("foo.jpg");
        assertEquals("foo.jpg", image.getFilename());
    }

    @Test
    public void testImageEvaluation() {
        Image image = new Image("foo.jpg");
        RGBColor result = image.evaluate(0.0, 0.0);

        // Result should be a valid RGB color
        assertNotNull(result);
        assertTrue(result.getRed() >= -1.0 && result.getRed() <= 1.0);
        assertTrue(result.getGreen() >= -1.0 && result.getGreen() <= 1.0);
        assertTrue(result.getBlue() >= -1.0 && result.getBlue() <= 1.0);
    }

    @Test
    public void testImageToString() {
        Image image = new Image("foo.jpg");
        assertEquals("Image(foo.jpg)", image.toString());
    }

    @Test
    public void testQuotedStringBecomesImage() {
        // When parsing a quoted string, it should become an Image
        ExpressionTreeNode e = parser.makeExpression("\"foo.jpg\"");

        assertNotNull(e);
        assertTrue(e instanceof Image);
        assertEquals(new Image("foo.jpg"), e);
    }

    @Test
    public void testTokenizeQuotedString() {
        String expression = "\"foo.jpg\"";
        List<Token> tokens = tokenizer.parseTokens(expression);

        assertEquals(1, tokens.size());
        assertEquals(new ImageToken("foo.jpg"), tokens.get(0));
    }
}
