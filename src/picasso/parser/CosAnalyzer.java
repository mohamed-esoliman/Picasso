
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Cos;


/**
 * Handles parsing the Cosine Function.
 * 
 * @author Kriya Shah
 * 
 */
public class CosAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new Cos(paramETN);
	}

}
