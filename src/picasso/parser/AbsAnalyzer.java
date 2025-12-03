
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Abs;


/**
 * Handles parsing the Absolute Function.
 * 
 * @author Kriya Shah
 * 
 */
public class AbsAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Abs(paramETN);
	}

}
