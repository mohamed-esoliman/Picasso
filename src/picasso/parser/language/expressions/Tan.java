
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the tangent function in the Picasso language.
 * 
 * @author Mohamed Soliman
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
		double red, green, blue;
		
		// Tan is undefined when the cos value is 0
		// Since tan = sin / cos

		if (Math.cos(result.getRed()) == 0) {
			red = 0;
		} else {
			red = Math.tan(result.getRed());
		}
		
		if (Math.cos(result.getGreen()) == 0) {
			green = 0;
		} else {
			green = Math.tan(result.getGreen());
		}
		
		if (Math.cos(result.getBlue()) == 0) {
			blue = 0;
		} else {
			blue = Math.tan(result.getBlue());
		}

		return new RGBColor(red, green, blue);
	}

}
