package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the clamp function in the Picasso language.
 * Restricts values to the range [-1, 1].
 * 
 * @author Mohamed Soliman
 */
public class Clamp extends UnaryFunction {

	/**
	 * Create a clamp expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to clamp
	 */
	public Clamp(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the clamp of
	 * the function's parameter.
	 * 
	 * @return the color from evaluating the clamp of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red = clamp(result.getRed());
		double green = clamp(result.getGreen());
		double blue = clamp(result.getBlue());

		return new RGBColor(red, green, blue);
	}

	/**
	 * Clamps a single value to the range [-1, 1].
	 * This is a static utility method that can be used by other classes.
	 * 
	 * @param value the value to clamp
	 * @return the clamped value within [-1, 1]
	 */
	public static double clamp(double value) {
		if (value > RGBColor.COLOR_MAX) {
			return RGBColor.COLOR_MAX;
		}
		if (value < RGBColor.COLOR_MIN) {
			return RGBColor.COLOR_MIN;
		}
		return value;
	}

}
