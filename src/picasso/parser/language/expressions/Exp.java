
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the exponential function in the Picasso language.
 * Raises Euler's number (e) to the power of the given parameter.
 * 
 * @author Mohamed Soliman
 */
public class Exp extends UnaryFunction {

	/**
	 * Creates an exponent function that takes the given expression as a parameter.
	 * 
	 * @param param the expression to which to apply the exponent function.
	 */
	public Exp(ExpressionTreeNode param) {
		super(param);
	}
	
	/**
	 * Evaluates the expression at the given x and y coordinates by evaluating the exponent of the function's
	 * parameters.
	 * 
	 * @param x the x coordinate 
	 * @param y the y coordinate 
	 * @return the color from evaluating the expression's parameters.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.exp(result.getRed());
		double green = Math.exp(result.getGreen());
		double blue = Math.exp(result.getBlue());

		return new RGBColor(red, green, blue);
	}

}
