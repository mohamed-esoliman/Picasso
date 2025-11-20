package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.language.expressions.Sine;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the Sine function.
 * 
 * @author Brenda Iradukunda
 * 
 */


public class SinAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Sine(paramETN);
	}

}

