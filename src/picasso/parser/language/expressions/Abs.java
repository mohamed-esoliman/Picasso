
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the absolute value function in the Picasso language.
 * 
 * @author Mohamed Soliman
 */
public class Abs extends UnaryFunction {

	/**
	 * Creates an absolute function that takes the given expression as a parameter.
	 * 
	 * @param param the expression to absolute.
	 */
	public Abs(ExpressionTreeNode param) {
		super(param);
	}
	
	/**
	 * Evaluates this expression at the given x and y points by evaluating the absolute value of the given
	 * function's parameters.
	 * 
	 * @return the color from evaluating the absolute of the expression's parameter.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.abs(result.getRed());
		double green = Math.abs(result.getGreen());
		double blue = Math.abs(result.getBlue());

		return new RGBColor(red, green, blue);
	}

}
