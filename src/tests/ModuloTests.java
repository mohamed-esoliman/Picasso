package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Modulo;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.operations.ModToken;

/**
 * Class that uses JUnit5 to test the binary function, Modulo.
 * 
 * @author Brenda Iradukunda
 */

public class ModuloTests {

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
	public void testModuloEvaluation() {
		Modulo moduloTree = new Modulo(new X(), new Y());

		assertEquals(new RGBColor(1, 1, 1), moduloTree.evaluate(5, 2));
		assertEquals(new RGBColor(0, 0, 0), moduloTree.evaluate(4, 2));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), moduloTree.evaluate(2.5, 2));
	}

	@Test
	public void moduloFunctionTests() {
		ExpressionTreeNode result = parser.makeExpression("modulo(x, y)");
		assertEquals(new Modulo(new X(), new Y()), result);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode modulo = new Modulo(new X(), new Y());
		assertEquals("Modulo(x, y)", modulo.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode m1 = new Modulo(new X(), new Y());
		ExpressionTreeNode m2 = new Modulo(new X(), new Y());
		ExpressionTreeNode different = new Modulo(new Y(), new X());

		assertEquals(m1, m2);
		assertNotEquals(m1, different);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "modulo(x, y)";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(new ModToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
	}
}
