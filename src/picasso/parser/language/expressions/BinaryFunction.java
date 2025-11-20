
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a function that takes two arguments.
 * 
 * @author Kriya Shah
 */
public abstract class BinaryFunction extends ExpressionTreeNode {
	
	ExpressionTreeNode paramLeft;
	ExpressionTreeNode paramRight;

	/**
	 * 
	 */
	public BinaryFunction() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public RGBColor evaluate(double x, double y) {
		// TODO Auto-generated method stub
		return null;
	}

}
