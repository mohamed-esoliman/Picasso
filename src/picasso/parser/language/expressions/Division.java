package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the division operation in the Picasso language.
 * 
 * @author Brenda Iradukunda
 * @author Christian Hindsberg 
 * for divide by 0 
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

        double red;
        double green;
        double blue;

        //logic for division taking denominator of 0 into account
        if (right.getRed() == 0) {
            red = 0;
        } else {
            red = left.getRed() / right.getRed();
        }

       
        if (right.getGreen() == 0) {
            green = 0;   
        } else {
            green = left.getGreen() / right.getGreen();
        }

        
        if (right.getBlue() == 0) {
            blue = 0;    
        } else {
            blue = left.getBlue() / right.getBlue();
        }

        return new RGBColor(red, green, blue);
    }
}