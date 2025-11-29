package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the division operation in the Picasso language.
 * 
 * @author Brenda Iradukunda
 * 
 */
public class Division extends BinaryFunction {

	/**
	 * Create a division operation that takes as two parameters the given expression
	 * 
	 * @param param the expression to divide
	 */
	public Division(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
		
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the division of
	 * the operation's parameters.
	 * 
	 * @return the color from evaluating the division of the expression's parameters
	 */
		
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = paramLeft.evaluate(x, y);
		RGBColor right = paramRight.evaluate(x, y);
			
		double red = left.getRed() / right.getRed();
		double green = left.getGreen() / right.getGreen();
		double blue = left.getBlue() / right.getBlue();

		return new RGBColor(red, green, blue);
	}

}