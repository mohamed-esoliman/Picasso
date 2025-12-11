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
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Negation;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.NegationToken;

/**
 * Tests for the negation unary operator 
 * 
 * @author Mohamed Soliman 
 * 
 */
class NegationTests {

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
        Negation negation = new Negation(new X());
        assertEquals("Negation(x)", negation.toString());
    }

    @Test
	public void testNegationEvaluation() {
		Negation negation = new Negation(new X());

		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), negation.evaluate(0, 0));
		assertEquals(new RGBColor(-1, -1, -1), negation.evaluate(1, 0));
		assertEquals(new RGBColor(1, 1, 1), negation.evaluate(-1, 0));
		
		
		// bit more bit test
		negation = new Negation(new Addition(new Y(), new X()));
		assertEquals(new RGBColor(-1, -1, -1), negation.evaluate(0.5, 0.5));
		assertEquals(new RGBColor(0.4, 0.4, 0.4), negation.evaluate(-0.2, -0.2));
		assertEquals(new RGBColor(0, 0, 0), negation.evaluate(-0.2, 0.2));
	}

	@Test
	public void negationOperationTest() {
		ExpressionTreeNode e = parser.makeExpression("!x");
		assertEquals(new Negation(new X()), e);

		e = parser.makeExpression("!(x + y)");
		assertEquals(new Negation(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode negation = new Negation(new Y());
		ExpressionTreeNode negationSame = new Negation(new Y());
		ExpressionTreeNode negationDifferent = new Negation(new X());

		assertEquals(negation, negation);
		assertEquals(negationSame, negation);

		assertNotEquals(negation, negationDifferent);
		assertNotEquals(negationDifferent, negationSame);


		// Test if negation is different from floor  
		ExpressionTreeNode floor = new Floor(new Y());
		assertNotEquals(negation, floor);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "!x";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new NegationToken(), tokens.get(0));
		assertEquals(new IdentifierToken("x"), tokens.get(1));
	}
}
        
