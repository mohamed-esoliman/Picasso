package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;

/**
 * Handles parsing the negation operator.
 * 
 * @author Mohamed Soliman
 */
public class NegationAnalyzer extends UnaryOperationAnalyzer {

	@Override
	protected ExpressionTreeNode newUnaryNode(ExpressionTreeNode param) {
		return new Negation(param);
	}

}
