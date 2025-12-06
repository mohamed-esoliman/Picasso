
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Tan;


/**
 * Handles parsing the Tan Function.
 * 
 * @author Kriya Shah
 * 
 */
public class TanAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Tan(paramETN);
	}

}
