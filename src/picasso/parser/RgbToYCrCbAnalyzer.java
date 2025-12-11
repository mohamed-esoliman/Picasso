
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RgbToYCrCb;


/**
 * Handles parsing the RGB to YCrCb color space conversion function.
 * 
 * @author Mohamed Soliman
 */
public class RgbToYCrCbAnalyzer extends UnaryFunctionAnalyzer {
	
	/**
	 * Creates an expression tree node for the RgbToYCrCb function.
	 * 
	 * @return the expression tree node for the RgbToYCrCb function.
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new RgbToYCrCb(paramETN);
	}

}
