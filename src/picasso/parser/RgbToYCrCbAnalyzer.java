
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RgbToYCrCb;


/**
 * Handles parsing the RgbToYCrCb Function.
 * 
 * @author Kriya Shah
 * 
 */
public class RgbToYCrCbAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new RgbToYCrCb(paramETN);
	}

}
