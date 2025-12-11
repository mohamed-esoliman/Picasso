package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Floor;

/**
 * Handles parsing the floor function.
 * 
 * @author Mohamed Soliman
 */
public class FloorAnalyzer extends UnaryFunctionAnalyzer {

	/**
	 * Specifies how to generate a new node for Floor unary function
	 * 
	 * @param paramETN the inside expression
	 * @return a node containing this function applied to the input
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Floor(paramETN);
	}

}
