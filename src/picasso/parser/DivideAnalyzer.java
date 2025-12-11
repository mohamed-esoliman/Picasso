package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Division;

/**
 * Handles parsing the division operator.
 * 
 * @author Mohamed Soliman
 */
public class DivideAnalyzer extends BinaryOperationAnalyzer {

	/**
	 * Specifies how to generate a new node for Divide 
	 * 
	 * @param left the numerator
	 * @param right the denominator
	 * @return a node containing this function applied to the input 
	 */
	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Division(left, right);
	}

}
