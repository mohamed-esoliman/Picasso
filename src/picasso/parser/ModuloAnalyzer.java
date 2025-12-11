package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Modulo;

/**
 * Handles parsing the modulo operator.
 * 
 * @author Mohamed Soliman
 */
public class ModuloAnalyzer extends BinaryOperationAnalyzer {

	/**
	 * Specifies how to generate a new node for Modulo operation 
	 * 
	 * @param left the first number 
	 * @param right the second number
	 * @return a node containing this function applied to the input 
	 */
	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Modulo(left, right);
	}

}
