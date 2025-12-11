
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Abs;


/**
 * Handles parsing the absolute value function.
 * 
 * @author Mohamed Soliman
 */
public class AbsAnalyzer extends UnaryFunctionAnalyzer {

	
	/**
	 * Specifies how to generate a new node for Absolute function 
	 * 
	 * @param paramETN the inside expression 
	 * @return a node containing this function applied to the input 
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Abs(paramETN);
	}

}
