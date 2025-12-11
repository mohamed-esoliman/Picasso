package picasso.parser.language;

import picasso.parser.language.expressions.RGBColor;

/**
 * Interface for expressions that can be evaluated to produce an RGB color.
 * 
 * @author Mohamed Soliman
 */
public interface EvaluatableExpression {
	public RGBColor evaluate(double x, double y);

}
