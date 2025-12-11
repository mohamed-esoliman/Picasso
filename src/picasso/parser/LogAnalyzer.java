
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Log;


/**
 * Handles parsing the natural logarithm function.
 * 
 * @author Mohamed Soliman
 */
public class LogAnalyzer extends UnaryFunctionAnalyzer {
	
	/**
	 * Creates the expression tree node for the Log function.
	 * 
	 * @return the expression tree node for the Log function.
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Log(paramETN);
	}

}