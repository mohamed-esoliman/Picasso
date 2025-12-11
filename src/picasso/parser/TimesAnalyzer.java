package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Multiplication;

/**
 * Handles parsing the multiplication operator.
 * 
 * @author Mohamed Soliman
 */
public class TimesAnalyzer extends BinaryOperationAnalyzer {

	/**
	 * Specifies how to generate a new node for multiplication  
	 * 
	 * @param left the first number 
	 * @param right the second number
	 * @return a node containing this function applied to the input 
	 */
	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Multiplication(left, right);
	}

}
