package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.language.expressions.Sin;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the Sine function.
 * 
 * @author Brenda Iradukunda
 * 
 */


public class SinAnalyzer extends UnaryFunctionAnalyzer {

	/**
	 * Specifies how to generate a new node for sin unary function
	 * 
	 * @param paramETN the inside expression
	 * @return a node containing this function applied to the input
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Sin(paramETN);
	}

}

