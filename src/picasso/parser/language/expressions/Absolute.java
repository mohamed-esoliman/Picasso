
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the absolute function in the Picasso language.
 * 
 * @author Kriya Shah
 */
public class Absolute extends UnaryFunction {

	/**
	 * @param param the expression to absolute.
	 */
	public Absolute(ExpressionTreeNode param) {
		super(param);
	}
	
	/**
	 * Evaluates this expression at the given x and y points by evaluating the absolute value of the given
	 * function's parameters.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		// TODO Auto-generated method stub
		return null;
	}

}
