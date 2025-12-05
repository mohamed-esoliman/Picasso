package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the modulo operation in the Picasso language.
 * 
 * @author Brenda Iradukunda
 * 
 */
public class Modulo extends BinaryFunction {

	/**
	 * Create a modulo expression that takes as two parameters the given expression
	 * 
	 * @param param the expression to floor
	 */
	public Modulo(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
		
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the modulo of
	 * the operation's parameters.
	 * 
	 * @return the color from evaluating the modulo of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor left = paramLeft.evaluate(x, y);
		RGBColor right = paramRight.evaluate(x, y);
		
		double red;
		double green;
		double blue;
		
		
		if (right.getRed() == 0) {
            red = 0;
        } else {
            red = left.getRed() % right.getRed();
        }

       
        if (right.getGreen() == 0) {
            green = 0;   
        } else {
            green = left.getGreen() % right.getGreen();
        }

        
        if (right.getBlue() == 0) {
            blue = 0;    
        } else {
            blue = left.getBlue() % right.getBlue();
        }

		return new RGBColor(red, green, blue);
	}

}