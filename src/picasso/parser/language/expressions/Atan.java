
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the arctangent function in the Picasso language.
 * 
 * @author Mohamed Soliman
 */
public class Atan extends UnaryFunction {

	/**
	 * Creates a arctan expression that takes the given expression as a parameter.
	 * 
	 * @param param the expression to which to apply the arctan function.
	 */
	public Atan(ExpressionTreeNode param) {
		super(param);
	}
	
	/**
	 * Evaluates the expression at the given x and y coordinates by evaluating the arctan of the function's
	 * parameters.
	 * 
	 * @return the color from evaluating the expression's parameters.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = Math.atan(result.getRed());
		double green = Math.atan(result.getGreen());
		double blue = Math.atan(result.getBlue());

		return new RGBColor(red, green, blue);
	}

}
