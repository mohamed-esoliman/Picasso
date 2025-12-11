
package picasso.parser.language.expressions;

import picasso.parser.IdentifierAnalyzer;
import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the assignment operation in the Picasso language.
 * Used for assigning expressions to variables.
 * 
 * @author Mohamed Soliman
 */
public class Assignment extends BinaryFunction {

	/**
	 * @param left the left parameter
	 * @param right the value to add to the left parameter.
	 */
	public Assignment(ExpressionTreeNode left, ExpressionTreeNode right) {
		super(left, right);
	}

	@Override
	public RGBColor evaluate(double x, double y) {
		// When we evaluate for equality (assignment), we just do that here
		// Only issue maybe is that evaluate() gets called on every pixel
		// But we might want to assign just once to avoid unnecessary evaluate() calls
		// however, I don't think these repeated calls will be harmful
		
		Variable var = (Variable) paramLeft;
		
		// Check if paramRight is actually valid before setting variable 
		RGBColor result = paramRight.evaluate(x, y);
		IdentifierAnalyzer.setIdToExpression(var.getName(), paramRight);
		
		// For now, we default to showing the assigned expression on the canvas
		double red = result.getRed();
		double green = result.getGreen();
		double blue = result.getBlue();
		
		return new RGBColor(red, green, blue);

	}

}
