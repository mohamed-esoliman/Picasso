
package picasso.parser;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RandomPicasso;

/**
 * Handles parsing the random function.
 * 
 * @author Mohamed Soliman
 */
public class RandomAnalyzer extends NoArgumentFunctionAnalyzer {

	/**
	 * Provides an expression tree node of the random function.
	 * 
	 * @return the expression tree node of the random function.
	 */
	@Override
	protected ExpressionTreeNode newNode() {
		return new RandomPicasso();
	}

}
