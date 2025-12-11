
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Tan;


/**
 * Handles parsing the tangent function.
 * 
 * @author Mohamed Soliman
 */
public class TanAnalyzer extends UnaryFunctionAnalyzer {
	
	/**
	 * Creates the expression tree node for the Tan function.
	 * 
	 * @return the expression tree node for the Tan function.
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Tan(paramETN);
	}

}
