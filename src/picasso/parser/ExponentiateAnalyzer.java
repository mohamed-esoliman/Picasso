package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exponentiation;

/**
 * Handles parsing the exponentiation operator.
 * 
 * @author Mohamed Soliman
 */
public class ExponentiateAnalyzer extends BinaryOperationAnalyzer {

	
	/**
	 * Specifies how to generate a new node for Exponentiate 
	 * 
	 * @param left the number 
	 * @param right the power to raise the number 
	 * @return a node containing this function applied to the input 
	 */

	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Exponentiation(left, right);
	}

}
