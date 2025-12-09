
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the log function in the Picasso language.
 * 
 * @author Kriya Shah
 */
public class Log extends UnaryFunction {

	/**
	 * Creates a log expression that takes the given expression as a parameter.
	 * 
	 * @param param the expression to which to apply the log function.
	 */
	public Log(ExpressionTreeNode param) {
		super(param);
	}
	
	/**
	 * Evaluates the expression at the given x and y coordinates by evaluating the log of the function's
	 * parameters.
	 * 
	 * @return the color from evaluating the expression's parameters.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
	    RGBColor result = param.evaluate(x, y);

	    double r = result.getRed();
	    double g = result.getGreen();
	    double b = result.getBlue();

	    return new RGBColor(
	        (r == 0 ? Double.NaN : Math.log(Math.abs(r))),
	        (g == 0 ? Double.NaN : Math.log(Math.abs(g))),
	        (b == 0 ? Double.NaN : Math.log(Math.abs(b)))
	    );
	}
}


