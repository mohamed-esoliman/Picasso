package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Subtraction;

/**
 * Handles parsing the subtraction operator.
 * 
 * @author Mohamed Soliman
 */
public class MinusAnalyzer extends BinaryOperationAnalyzer {

	/**
	 * Specifies how to generate a new node for Subtraction 
	 * 
	 * @param left the first number 
	 * @param right the second number
	 * @return a node containing this function applied to the input 
	 */
	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Subtraction(left, right);
	}

}
