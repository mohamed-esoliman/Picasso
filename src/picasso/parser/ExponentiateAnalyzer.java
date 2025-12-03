package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exponentiation;

/**
 * Handles parsing the Exponentiation token.
 */
public class ExponentiateAnalyzer extends BinaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Exponentiation(left, right);
	}

}
