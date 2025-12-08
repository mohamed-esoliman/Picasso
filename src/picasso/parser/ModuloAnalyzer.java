package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Modulo;

/**
 * Handles parsing the Module token.
 */
public class ModuloAnalyzer extends BinaryOperationAnalyzer {

	@Override
	protected ExpressionTreeNode newBinaryNode(ExpressionTreeNode left, ExpressionTreeNode right) {
		return new Modulo(left, right);
	}

}
