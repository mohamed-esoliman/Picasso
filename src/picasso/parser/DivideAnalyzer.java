package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Division;

/**
 * Handles parsing the division token.
 */
public class DivideAnalyzer extends BinaryOperationAnalyzer {

	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Division(left, right);
	}

}
