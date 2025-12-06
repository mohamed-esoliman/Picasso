
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Cos;


/**
 * Handles parsing the Cos Function.
 * 
 * @author Kriya Shah
 * 
 */
public class CosAnalyzer extends UnaryFunctionAnalyzer {
	
	/**
	 * Creates the expression tree node for the Cos function.
	 * 
	 * @return the expression tree node for the Cos function.
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Cos(paramETN);
	}

}
