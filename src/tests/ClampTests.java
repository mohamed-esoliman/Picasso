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
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ClampToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Kidus Tegene 
 */
class ClampTests {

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
	public void testClampEvaluation() {
		Clamp myTree = new Clamp(new X());

		// some straightforward tests
		assertEquals(new RGBColor(.4, .4, .4), myTree.evaluate(.4, -1));
		assertEquals(new RGBColor(.999, .999, .999), myTree.evaluate(.999, -1));
		assertEquals(new RGBColor(-.7, -.7, -.7), myTree.evaluate(-.7, -1));
		
		
		// test negative values less than or equal to -1, should be clamped to -1
		for (int i = -10; i <= -1; i++) {
			assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(i, i));
		}
		
		// test positive greater than than or equal to 1, should be clamped to 1
		for (int i = 1; i <= 10; i++) {
			assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(i, i));
		}

		// test the ints; remember that y's value doesn't matter
		for (int i = -1; i <= 1; i++) {
			assertEquals(new RGBColor(i, i, i), myTree.evaluate(i, -i));
			assertEquals(new RGBColor(i, i, i), myTree.evaluate(i, i));
		}

		double[] tests = { -10.123, -1.1111, -.7, -.00001, .000001, .5, 1.566, 8.21 };

		for (double testVal : tests) {
			double clampOfTestVal = Math.clamp(testVal, -1, 1);
			assertEquals(new RGBColor(clampOfTestVal, clampOfTestVal, clampOfTestVal), myTree.evaluate(testVal, -1));
			assertEquals(new RGBColor(clampOfTestVal, clampOfTestVal, clampOfTestVal),
					myTree.evaluate(testVal, testVal));
		}
	}

	@Test
	public void clampFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("clamp( x )");
		assertEquals(new Clamp(new X()), e);

		e = parser.makeExpression("clamp( x + y )");
		assertEquals(new Clamp(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode clamp = new Clamp(new Y());
		assertEquals("Clamp(y)", clamp.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode clamp = new Clamp(new Y());
		ExpressionTreeNode clampSame = new Clamp(new Y());
		ExpressionTreeNode clampDifferent = new Clamp(new X());

		assertEquals(clamp, clamp);
		assertEquals(clampSame, clamp);

		assertNotEquals(clamp, clampDifferent);
		assertNotEquals(clampDifferent, clampSame);

		// should have some more tests, e.g., that another unary function doesn't equal
		// clamp
		
		// Test if clamp is different from clamp
		ExpressionTreeNode floor = new Floor(new Y());
		assertNotEquals(clamp, floor);

	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "clamp(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ClampToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
}
