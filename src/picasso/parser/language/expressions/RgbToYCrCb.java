
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the rgbToYCrCb function in the Picasso language, which converts a RGB color to
 * luminance/chrominance space.
 * 
 * @author Kriya Shah
 */
public class RgbToYCrCb extends UnaryFunction {

	/**
	 * Creates an RgbToYCrCb function that takes the given parameter as an expression.
	 * 
	 * @param param the expression to which to apply the RgbToYCrCb function.
	 */
	public RgbToYCrCb(ExpressionTreeNode param) {
		super(param);
	}
	
	/**
	 * Evaluates the expression at the given x and y coordinates by converting RGB to luminance/chrominance
	 * space.
	 * 
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @return the color from evaluating the expression's parameters.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor rgb = param.evaluate(x, y);

        //Convert [-1,1] to [-0.5,0.5]
        double r = (rgb.getRed() + 1) / 2.0 - 0.5;
        double g = (rgb.getGreen() + 1) / 2.0 - 0.5;
        double b = (rgb.getBlue() + 1) / 2.0 - 0.5;
        
        //Convert to luminance/chrominance space
        double y2 = (0.299 * r) + (0.587 * g) + (0.114 * b);
        double u = (-0.14713 * r) + (-0.28886 * g) + (0.436 * b);
        double v = (0.615 * r) + (-0.51499 * g) + (-0.10001 * b);
        
        //Convert back from [-0.5,-0.5] to [-1,1]
        double r2 = y2 * 2;
        double g2 = u * 2;
        double b2 = v * 2; 
        
        //Return the result
        return new RGBColor(r2, g2, b2);
	}

}
