
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.YCrCbToRGB;


/**
 * Handles parsing the YCrCbToRGB Function.
 * 
 * @author Kriya Shah
 * 
 */
public class YCrCbToRGBAnalyzer extends UnaryFunctionAnalyzer {
	
	/**
	 * Creates an expression tree node for the YCrCbToRGB function.
	 * 
	 * @return the expression tree node for the YCrCbToRGB function.
	 */
	@Override
	protected ExpressionTreeNode newNode(ExpressionTreeNode paramETN) {
		return new YCrCbToRGB(paramETN);
	}

}
