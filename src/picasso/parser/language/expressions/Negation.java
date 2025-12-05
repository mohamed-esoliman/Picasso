package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the Negation operator in the Picasso language.
 * 
 * @author Robert C. Duvall
 * @author Kidus Tegene 
 * 
 */
public class Negation extends UnaryFunction {

	/**
	 * Create a negation expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to floor
	 */
	public Negation(ExpressionTreeNode param) {
		super(param);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the negation of
	 * the function's parameter.
	 * 
	 * @return the color from evaluating the negation of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		
		double red = -1 * result.getRed();
		double green = -1 * result.getGreen();
		double blue = -1 * result.getBlue();
		
		return new RGBColor(red, green, blue);
	}

}
