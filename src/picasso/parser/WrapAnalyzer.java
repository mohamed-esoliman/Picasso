package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Wrap;

/**
 * Handles parsing the wrap function.
 * 
 * @author Mohamed Soliman
 */
public class WrapAnalyzer extends UnaryFunctionAnalyzer {
		
	/**
	 * Specifies how to generate a new node for wrap unary function
	 * 
	 * @param paramETN the inside expression
	 * @return a node containing this function applied to the input
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode param) {
		return new Wrap(param);
	}

}

