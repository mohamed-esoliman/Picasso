package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Multiplication;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.operations.TimesToken;

/**
 * Class that uses JUnit5 to test the binary function, Multiplication.
 * 
 * @author Brenda Iradukunda
 */


public class MultiplicationTests {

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
	public void testMultiplicationEvaluation() {
		Multiplication multiplicationTree = new Multiplication(new X(), new Y());

		assertEquals(new RGBColor(0, 0, 0), multiplicationTree.evaluate(0, 1));
		assertEquals(new RGBColor(1, 1, 1), multiplicationTree.evaluate(1, 1));
		assertEquals(new RGBColor(-2, -2, -2), multiplicationTree.evaluate(-1, 2));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), multiplicationTree.evaluate(1.0, 0.5));
	}

	@Test
	public void multiplicationFunctionTests() {
		ExpressionTreeNode result = parser.makeExpression("multiplication(x, y)");
		assertEquals(new Multiplication(new X(), new Y()), result);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode multiplication = new Multiplication(new X(), new Y());
		assertEquals("Multiplication(x, y)", multiplication.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode m1 = new Multiplication(new X(), new Y());
		ExpressionTreeNode m2 = new Multiplication(new X(), new Y());
		ExpressionTreeNode mDifferent = new Multiplication(new Y(), new X());

		assertEquals(m1, m2);
		assertNotEquals(m1, mDifferent);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "multiplication(x, y)";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(new TimesToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
	}
}
