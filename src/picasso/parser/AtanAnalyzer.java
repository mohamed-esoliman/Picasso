
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Atan;


/**
 * Handles parsing the arctangent function.
 * 
 * @author Mohamed Soliman
 */
public class AtanAnalyzer extends UnaryFunctionAnalyzer {
	
	/**
	 * Creates the expression tree node for the Atan function.
	 * 
	 * @return the expression tree node for the Atan function.
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Atan(paramETN);
	}

}