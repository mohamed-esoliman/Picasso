/**
 * 
 */
package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Absolute;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.AbsoluteToken;
import picasso.parser.tokens.functions.FloorToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Kriya Shah
 */
public class AbsoluteTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}

	@Test
	public void testAbsoluteEvaluation() {
		Absolute myTree = new Absolute(new X());

		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, -1));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, -1));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-1, -1));
		assertEquals(new RGBColor(-.7, -.7, -.7), myTree.evaluate(-.7, 1));

		// test the ints; remember that y's value doesn't matter
		for (int i = -1; i <= 1; i++) {
			assertEquals(new RGBColor(i, i, i), myTree.evaluate(i, -i));
			assertEquals(new RGBColor(i, i, i), myTree.evaluate(i, i));
		}

		double[] tests = { -.7, -.00001, .000001, .5 };

		for (double testVal : tests) {
			double absOfTestVal = Math.abs(testVal);
			assertEquals(new RGBColor(absOfTestVal, absOfTestVal, absOfTestVal), myTree.evaluate(testVal, -1));
			assertEquals(new RGBColor(absOfTestVal, absOfTestVal, absOfTestVal), myTree.evaluate(testVal, testVal));
		}
	}

	@Test
	public void absoluteFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("absolute( x )");
		assertEquals(new Absolute(new X()), e);

		e = parser.makeExpression("absolute( x + y )");
		assertEquals(new Absolute(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode absolute = new Absolute(new Y());
		assertEquals("Absolute(y)", absolute.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode absolute = new Absolute(new Y());
		ExpressionTreeNode absoluteSame = new Absolute(new Y());
		ExpressionTreeNode absoluteDifferent = new Absolute(new X());
		ExpressionTreeNode floor = new Floor(new X());

		assertEquals(absolute, absolute);
		assertEquals(absoluteSame, absolute);

		assertNotEquals(absolute, absoluteDifferent);
		assertNotEquals(absoluteDifferent, absoluteSame);

		// Checking that another unary function doesn't equal absolute.
		assertNotEquals(absolute, floor);
		assertNotEquals(absoluteDifferent, floor);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "absolute(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new AbsoluteToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
