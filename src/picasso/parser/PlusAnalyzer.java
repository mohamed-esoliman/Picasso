package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;

/**
 * Handles parsing the plus or "addition function".
 * 
 * @author Robert C. Duvall
 * @author Sara Sprenkle
 * 
 */
public class PlusAnalyzer extends BinaryOperationAnalyzer {


	/**
	 * Specifies how to generate a new node for Addition 
	 * 
	 * @param left the first number 
	 * @param right the second number
	 * @return a node containing this function applied to the input 
	 */
	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Addition(left, right);
	}

}
