package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;

/**
 * Handles parsing the plus or "addition function".
 * 
 * @author Robert C. Duvall
 * @author Sara Sprenkle
 * @author Kidus Tegene
 * 
 */
public class NegationAnalyzer extends UnaryOperationAnalyzer {

	@Override
	protected ExpressionTreeNode newUnaryNode(ExpressionTreeNode param) {
		return new Negation(param);
	}

}
