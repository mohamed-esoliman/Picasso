
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the yCrCbToRGB function in the Picasso language, which converts to RGB from
 * luminance/chrominance space.
 * 
 * @author Kriya Shah
 */
public class YCrCbToRGB extends UnaryFunction {

	/**
	 * Creates an YCrCbToRGB function that takes the given parameter as an expression.
	 * 
	 * @param param the expression to which to apply the YCrCbToRGB function.
	 */
	public YCrCbToRGB(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates the expression at the given x and y coordinates by converting to RGB from
	 * luminance/chrominance space.
	 * 
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @return the color from evaluating the expression's parameters.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor yuv = param.evaluate(x, y);

        //Convert [-1,1] to [0,1]
        double y2 = (yuv.getRed() + 1) / 2.0;
        double u = (yuv.getGreen() + 1) / 2.0;
        double v = (yuv.getBlue() + 1) / 2.0;
        
        //Convert to RGB
        double r = y2 + (1.13983 * v);
        double g = y2 + (-0.39465 * u) + (-0.58060 * v);
        double b = y2 + (2.03211 * u);
        
        //Convert back from [0,1] to [-1,1]
        double r2 = (r * 2) - 1;
        double g2 = (g * 2) - 1;
        double b2 = (b * 2) - 1;
        
        //Return the result
        return new RGBColor(r2, g2, b2);
	}

}

