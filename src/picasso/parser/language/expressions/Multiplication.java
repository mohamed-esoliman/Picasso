package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the multiplication operation in the Picasso language.
 * 
 * @author Brenda Iradukunda
 * 
 */
public class Multiplication extends BinaryFunction {

	/**
	 * Create a multiplication expression that takes as a parameter the given expression
	 * 
	 * @param param the expression to floor
	 */
	public Multiplication(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
		
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the multiplication of
	 * the operation's parameters.
	 * 
	 * @return the color from evaluating the multiplication of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = paramLeft.evaluate(x, y);
		RGBColor right = paramRight.evaluate(x, y);
		
		double red = left.getRed() * right.getRed();
		double green = left.getGreen() * right.getGreen();
		double blue = left.getBlue() * right.getBlue();

		return new RGBColor(red, green, blue);
	}

}