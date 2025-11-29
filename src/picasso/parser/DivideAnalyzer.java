package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Division;

/**
 * Handles parsing the addition token.
 */
public class DivideAnalyzer extends BinaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Division(left, right);
	}

}
