
package picasso.parser.language.expressions;

import java.util.Random;

/**
 * Represents the random function in the Picasso language, which takes no parameters and returns a 
 * random, solid color.
 * 
 * @author Kriya Shah
 */
public class RandomPicasso extends NoArgumentFunction {

	/**
	 * Evaluates the expression at the given x and y coordinates by assigning the same random color to 
	 * each x and y coordinate.
	 * 
	 * @param x the x coordinate
	 * @param y the y coordinate
	 * @return a random color 
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		Random r = new Random();
		
		double red = signEvaluate() * r.nextDouble();
		double green = signEvaluate() * r.nextDouble();
		double blue = signEvaluate() * r.nextDouble();
		
		return new RGBColor(red, green, blue);
	}
	
	/**
	 * Determines what the sign (negative or positive) of the randomly R, G, and B values in the
	 * evaluate function will be.
	 * 
	 * @return the sign (negative or positive) of the R, G, or B value.
	 */
	public int signEvaluate() {
		Random r = new Random();
		int sign = r.nextInt(2);
		
		if (sign == 0) {
			sign = -1;
		}
		
		return sign;
	}

}
