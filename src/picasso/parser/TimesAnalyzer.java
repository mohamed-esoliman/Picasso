package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Multiplication;

/**
 * Handles parsing the multiplication token.
 */
public class TimesAnalyzer extends BinaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Multiplication(left, right);
	}

}
