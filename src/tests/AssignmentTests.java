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
import picasso.parser.PicassoUserException;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Variable;
import picasso.parser.language.expressions.Assignment;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.AssignmentToken;
import picasso.parser.tokens.operations.PlusToken;

/**
 * Tests for the assignment functionality
 * 
 * @author Mohamed Soliman
 */

class AssignmentTests {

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
	public void testVariableToString() {
		Variable var = new Variable("my_var");
		assertEquals("my_var", var.toString());
	}

	@Test
	public void testAssignmentToString() {
		ExpressionTreeNode assignment = new Assignment(new Variable("my_var"),
				new Addition(new X(), new Floor(new Y())));
		assertEquals("Assignment(my_var, Addition(x, Floor(y)))", assignment.toString());
	}

	@Test
	public void testVariableEquals() {
		ExpressionTreeNode variable = new Variable("my_var");
		ExpressionTreeNode variableSame = new Variable("my_var");
		ExpressionTreeNode variableDifferent = new Variable("not_my_var");

		assertEquals(variable, variable);
		assertEquals(variableSame, variable);

		assertNotEquals(variable, variableDifferent);
		assertNotEquals(variableDifferent, variableSame);
	}

	@Test
	public void testAssignmentEquals() {
		ExpressionTreeNode assignment = new Assignment(new Variable("my_var"), new X());
		ExpressionTreeNode assignmentSame = new Assignment(new Variable("my_var"), new X());
		ExpressionTreeNode assignmentDifferent = new Assignment(new Variable("not_my_var"), new X());

		assertEquals(assignment, assignment);
		assertEquals(assignmentSame, assignment);

		assertNotEquals(assignment, assignmentDifferent);
		assertNotEquals(assignmentDifferent, assignmentSame);
	}

	@Test
	public void testInvalidAssignmentStatements() {
		// Use unique variable names that won't be defined by other tests
		String[] invalidAssignments = { 
			"undefined_test_var",           // Undefined variable
			"new_undefined=",               // Missing right side
			"another_undefined",            // Another undefined variable
			"test_var=non_existent_var",    // Right side is undefined
			"x=y",                          // Can't reassign x
			"y=x",                          // Can't reassign y
			"+=x",                          // Missing left side
			"a=b=c=d"                       // Chained assignment not supported
		};
		
		for (String invalidAssignment : invalidAssignments) {
			assertThrows(picasso.parser.PicassoUserException.class, () -> {
				parser.makeExpression(invalidAssignment).evaluate(0, 0);
			}, "Expected exception for: " + invalidAssignment);
		}

		assertThrows(picasso.parser.PicassoUserException.class, () -> {
			parser.makeExpression("=").evaluate(0, 0);
		});
	}

	@Test
	public void testValidAssignmentStatements() {

		// Assign var to x+y
		ExpressionTreeNode expression = parser.makeExpression("var=x+y");
		expression.evaluate(0, 0);

		// Get the variable var and evaluate it at a couple of points
		expression = parser.makeExpression("var");
		assertEquals(new RGBColor(0, 0, 0), expression.evaluate(0, 0));
		assertEquals(new RGBColor(100, 100, 100), expression.evaluate(50, 50));
		
		
		// Test the expression directly from the variable, it should be defined now
		expression = new Variable("var");
		expression.evaluate(0, 0);

		// Get the variable var and evaluate it at a couple of points
		assertEquals(new RGBColor(0, 0, 0), expression.evaluate(0, 0));
		assertEquals(new RGBColor(100, 100, 100), expression.evaluate(50, 50));


	}

	@Test
	public void testAssignmentFunctions() {
		ExpressionTreeNode e = parser.makeExpression("my_var=x");
		assertEquals(new Assignment(new Variable("my_var"), new X()), e);

		e = parser.makeExpression("my_var=y+x");
		assertEquals(new Assignment(new Variable("my_var"), new Addition(new Y(), new X())), e);
	}

	@Test
	public void testTokenizeBasicExpresion() {
		String expression = "my_var=x+y";
		List<Token> tokens = tokenizer.parseTokens(expression);

		assertEquals(new IdentifierToken("my_var"), tokens.get(0));
		assertEquals(new AssignmentToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new PlusToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
	}
	
	@Test
	public void errorVariableDoesNotExist() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression("non_existent_variable");
		});
	}
	@Test
	public void errorIncorrectAssignment() {
		// Can not assign x
		assertThrows(PicassoUserException.class, () -> {
			ExpressionTreeNode e = parser.makeExpression("x=1");
			e.evaluate(0, 0);
		});

		// Can not assign y
		assertThrows(PicassoUserException.class, () -> {
			ExpressionTreeNode e = parser.makeExpression("y=1");
			e.evaluate(0, 0);
		});
		
		// Can not assign non-existent variable 
		assertThrows(PicassoUserException.class, () -> {
			ExpressionTreeNode e = parser.makeExpression("a=non_existent");
			e.evaluate(0, 0);
		});
		
		// Can not assign more than one token 
		assertThrows(PicassoUserException.class, () -> {
			ExpressionTreeNode e = parser.makeExpression("a+b=1");
			e.evaluate(0, 0);
		});
		
		// Left can not be empty
		assertThrows(PicassoUserException.class, () -> {
			ExpressionTreeNode e = parser.makeExpression("=x");
			e.evaluate(0, 0);
		});
		
		// Right can not be empty
		assertThrows(PicassoUserException.class, () -> {
			ExpressionTreeNode e = parser.makeExpression("x=");
			e.evaluate(0, 0);
		});

	}
}