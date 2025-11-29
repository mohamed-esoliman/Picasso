package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exponentiation;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.operations.ExponentiateToken;

/**
 * Class that uses JUnit5 to test the binary function, Exponentiation.
 * 
 * @author Brenda Iradukunda
 */

public class ExponentiationTests {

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
	public void testExponentiationEvaluation() {
		Exponentiation exponentiationTree = new Exponentiation(new X(), new Y());

		assertEquals(new RGBColor(1, 1, 1), exponentiationTree.evaluate(2, 0));
		assertEquals(new RGBColor(8, 8, 8), exponentiationTree.evaluate(2, 3));
		assertEquals(new RGBColor(0.25, 0.25, 0.25), exponentiationTree.evaluate(2, -2));
	}

	@Test
	public void exponentiationFunctionTests() {
		ExpressionTreeNode result = parser.makeExpression("exponentiation(x, y)");
		assertEquals(new Exponentiation(new X(), new Y()), result);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode exponentiation = new Exponentiation(new X(), new Y());
		assertEquals("Exponentiation(x, y)", exponentiation.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode e1 = new Exponentiation(new X(), new Y());
		ExpressionTreeNode e2 = new Exponentiation(new X(), new Y());
		ExpressionTreeNode different = new Exponentiation(new Y(), new X());

		assertEquals(e1, e2);
		assertNotEquals(e1, different);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "exponentiation(x, y)";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(new ExponentiateToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
	}
}
