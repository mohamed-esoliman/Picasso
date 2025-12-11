package tests;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

import picasso.parser.PicassoUserException;
import picasso.parser.ExpressionTreeGenerator;

/**
 * Tests of incorrect parsing of strings by the ExpressionTreeGenerator
 * 
 * @author Mohamed Soliman
 * 
 */
public class ErrorParsedEvaluatedTests {

	private ExpressionTreeGenerator parser;

	@BeforeEach
	public void setUp() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@Test
	public void errorConstantExpressionTest() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression("- 7");
		});
	}

	@Test
	public void errorUnrecognizedInputTest() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression("a");
		});
	}

	@Test
	public void errorTooFewArgsTest() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression("( .7 + )");
		});
	}

	@Test
	public void errorExtraOperandTest() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression("( .7 + .3 .5)");
		});
	}

	@Test
	public void errorExtraOperandTest2() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression("( .7 * .3 ) .5");
		});
	}

	@Test
	public void errorMissingRightParenTest() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression("( .7 * .3");
		});
	}

	@Test
	public void errorMissingLeftParenTest() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression(".7 * .3 )");
		});
	}
	
	@Test
	public void errorMissingFunctionParenTest() {
		assertThrows(PicassoUserException.class, () -> {
			parser.makeExpression("floor(x");
		});
	}

}
