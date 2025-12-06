
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the tangent function in the Picasso language.
 * 
 * @author Kriya Shah
 */
public class Tan extends UnaryFunction {

	/**
	 * Creates a tangent expression that takes the given expression as a parameter.
	 * 
	 * @param param the expression to which to apply the tangent function.
	 */
	public Tan(ExpressionTreeNode param) {
		super(param);
	}
	
	/**
	 * Evaluates the expression at the given x and y coordinates by evaluating the tangent of the function's
	 * parameters.
	 * 
	 * @return the color from evaluating the expression's parameters.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.tan(result.getRed());
		double green = Math.tan(result.getGreen());
		double blue = Math.tan(result.getBlue());

		return new RGBColor(red, green, blue);
	}

}
