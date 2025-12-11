package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Ceil;

/**
 * Handles parsing the ceiling function.
 * 
 * @author Mohamed Soliman
 */
public class CeilAnalyzer extends UnaryFunctionAnalyzer {

	/**
	 * Specifies how to generate a new node for Ceil
	 * 
	 * @param paramETN the inside expression
	 * @return a node containing this function applied to the input
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Ceil(paramETN);
	}

}