
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Handles parsing the addition token.
 */
public class AdditionAnalyzer extends BinaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Addition(left, right);
	}

}
