
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exp;


/**
 * Handles parsing the exponential function.
 * 
 * @author Mohamed Soliman
 */
public class ExpAnalyzer extends UnaryFunctionAnalyzer {
	
	/**
	 * Creates the expression tree node for the Exp function.
	 * 
	 * @return the expression tree node for the Exp function.
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Exp(paramETN);
	}

}
