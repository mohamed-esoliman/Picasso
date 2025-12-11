
package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the addition operation in the Picasso language.
 * 
 * @author Mohamed Soliman
 */
public class Addition extends BinaryFunction {

	/**
	 * @param left the left parameter
	 * @param right the value to add to the left parameter.
	 */
	public Addition(ExpressionTreeNode left, ExpressionTreeNode right) {
		super(left, right);
	}

	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = paramLeft.evaluate(x, y);
		RGBColor right = paramRight.evaluate(x, y);
		
		double red = left.getRed() + right.getRed();
		double green = left.getGreen() + right.getGreen();
		double blue = left.getBlue() + right.getBlue();

		return new RGBColor(red, green, blue);

	}

}
