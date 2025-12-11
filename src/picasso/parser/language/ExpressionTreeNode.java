package picasso.parser.language;

import picasso.parser.language.expressions.RGBColor;

/**
 * Abstract base class for all elements of the Picasso expression language.
 * All expression tree nodes must extend this class.
 * 
 * @author Mohamed Soliman
 */
public abstract class ExpressionTreeNode implements EvaluatableExpression {

	/**
	 * Evaluate this expression, given x and y
	 * 
	 * @param x the value of x
	 * @param y the value of y
	 * 
	 * @return the result of evaluating the expression for the given values of x and
	 *         y
	 */
	public abstract RGBColor evaluate(double x, double y);
}
