package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the wrap function in the Picasso language.
 * 
 * it makes sure each color component is in the [-1, 1] interval by wrapping
 * around whenever the value exceeds the bounds
 * 
 * @author Mohamed Soliman
 * 
 */
public class Wrap extends UnaryFunction {

    /**
     * Create a Wrap expression tree node with the given parameter
     * 
     * @param param the expression to wrap
     */
    public Wrap(ExpressionTreeNode param) {
        super(param);
    }

    @Override
    public RGBColor evaluate(double x, double y) {
        RGBColor value = param.evaluate(x, y);
        double wrappedRed = wrap(value.getRed());
        double wrappedGreen = wrap(value.getGreen());
        double wrappedBlue = wrap(value.getBlue());

        return new RGBColor(wrappedRed, wrappedGreen, wrappedBlue);
    }

    /**
     * Wraps a single value to the range [-1, 1].
     * This is a static utility method that can be used by other classes.
     * 
     * @param component the value to wrap
     * @return the wrapped value within [-1, 1]
     */
    public static double wrap(double component) {
        double min = RGBColor.COLOR_MIN;
        double max = RGBColor.COLOR_MAX;
        double range = max - min;

        if (component >= min && component <= max) {
            // if the component is within the bounds, just return it
            return component;
        }

        // shift the component to the minimum bound
        double shiftedComponent = component - min;

        // take the modulus with the range
        double wrappedComponent = shiftedComponent % range;

        // if the wrapped component is less than 0, add the range to it
        if (wrappedComponent < 0) {
            wrappedComponent += range;
        }

        // add the minimum bound to the wrapped component
        double finallyWrappedComponent = wrappedComponent + min;
        return finallyWrappedComponent;
    }
}
