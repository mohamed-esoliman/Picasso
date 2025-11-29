
package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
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
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.operations.AdditionToken;

/**
 * Class that uses JUnit5 to test the binary function, Addition.
 * 
 * @author Kriya Shah
 */
public class AdditionTests {
	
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
	public void testAdditionEvaluation() {
		Addition myTree = new Addition(new X(), new Y());

		// some straightforward tests
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(0, -1));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(1, -1));
		assertEquals(new RGBColor(-2, -2, -2), myTree.evaluate(-1, -1));
		assertEquals(new RGBColor(.3, .3, .3), myTree.evaluate(-.7, 1));

		// test the ints;
		for (int i = -1; i <= 1; i++) {
			assertEquals(new RGBColor(2*i, 2*i, 2*i), myTree.evaluate(i, i));
			assertEquals(new RGBColor(-(2*i), -(2*i), -(2*i)), myTree.evaluate(-i, -i));
		}
	}

	@Test
	public void additionFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("addition( x, y )");
		assertEquals(new Addition(new X(), new Y()), e);

		e = parser.makeExpression("addition( absolute(x), y )");
		assertEquals(new Addition(new Absolute(new X()), new Y()), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode addition = new Addition(new Y(), new X());
		assertEquals("Addition(y, x)", addition.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode addition = new Addition(new X(), new Y());
		ExpressionTreeNode additionSame = new Addition(new X(), new Y());
		ExpressionTreeNode additionDifferent = new Addition(new Y(), new X());
		ExpressionTreeNode floor = new Floor(new X());

		assertEquals(addition, addition);
		assertEquals(additionSame, addition);

		assertNotEquals(addition, additionDifferent);
		assertNotEquals(additionDifferent, additionSame);

		// Checking that no unary function equals Addition.
		assertNotEquals(addition, floor);
		assertNotEquals(additionDifferent, floor);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "addition(x, y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new AdditionToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
		
	}

}
