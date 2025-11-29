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
import picasso.parser.language.expressions.Subtraction;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.operations.MinusToken;

/**
 * Class that uses JUnit5 to test the binary function, Subtraction.
 * 
 * @author Brenda Iradukunda
 */

public class SubtractionTests {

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
	public void testSubtractionEvaluation() {
		Subtraction subtractionTree = new Subtraction(new X(), new Y());

		assertEquals(new RGBColor(1, 1, 1), subtractionTree.evaluate(1, 0));
		assertEquals(new RGBColor(0, 0, 0), subtractionTree.evaluate(1, 1));
		assertEquals(new RGBColor(-2, -2, -2), subtractionTree.evaluate(-1, 1));
		assertEquals(new RGBColor(1.5, 1.5, 1.5), subtractionTree.evaluate(2.0, 0.5));
	}

	@Test
	public void subtractionFunctionTests() {
		ExpressionTreeNode result = parser.makeExpression("subtraction(x, y)");
		assertEquals(new Subtraction(new X(), new Y()), result);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode subtraction = new Subtraction(new X(), new Y());
		assertEquals("Subtraction(x, y)", subtraction.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode subtraction1 = new Subtraction(new X(), new Y());
		ExpressionTreeNode subtraction2 = new Subtraction(new X(), new Y());
		ExpressionTreeNode subtractionDifferent = new Subtraction(new Y(), new X());

		assertEquals(subtraction1, subtraction2);
		assertNotEquals(subtraction1, subtractionDifferent);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "subtraction(x, y)";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(new MinusToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
	}
}
