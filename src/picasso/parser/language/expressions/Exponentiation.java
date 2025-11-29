package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the exponentiation operation in the Picasso language.
 * 
 * @author Brenda Iradukunda
 * 
 */
public class Exponentiation extends BinaryFunction {

	/**
	 * Create a exponentiation operation that takes as a parameter the given expression
	 * 
	 * @param param the expression to exponentiate
	 */
	public Exponentiation(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
		
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the exponentiation of
	 * the operation's parameter.
	 * 
	 * @return the color from evaluating the exponentiation of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = paramLeft.evaluate(x, y);
		RGBColor right = paramRight.evaluate(x, y);
		
		double red = Math.pow(left.getRed(), right.getRed());
		double green = Math.pow(left.getGreen(), right.getGreen());
		double blue = Math.pow(left.getBlue(), right.getBlue());

		return new RGBColor(red, green, blue);

	}

}