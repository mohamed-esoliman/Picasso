package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Division;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.operations.DivideToken;

/**
 * Class that uses JUnit5 to test the binary function, Division.
 * 
 * @author Brenda Iradukunda
 */

public class DivisionTests {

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
	public void testDivisionEvaluation() {
		Division divisionTree = new Division(new X(), new Y());

		assertEquals(new RGBColor(2, 2, 2), divisionTree.evaluate(2, 1));
		assertEquals(new RGBColor(-1, -1, -1), divisionTree.evaluate(-2, 2));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), divisionTree.evaluate(1, 2));
	}

	@Test
	public void divisionFunctionTests() {
		ExpressionTreeNode result = parser.makeExpression("division(x, y)");
		assertEquals(new Division(new X(), new Y()), result);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode division = new Division(new X(), new Y());
		assertEquals("Division(x, y)", division.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode d1 = new Division(new X(), new Y());
		ExpressionTreeNode d2 = new Division(new X(), new Y());
		ExpressionTreeNode dDifferent = new Division(new Y(), new X());

		assertEquals(d1, d2);
		assertNotEquals(d1, dDifferent);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "division(x, y)";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(new DivideToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
	}
}
