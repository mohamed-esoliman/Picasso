package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents an image clipping expression in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class ImageClip extends ImageFunction {

    /**
     * Constructs an ImageClip expression with the specified image and expressions
     *
     * @param image       The image to be clipped
     * @param xExpression The x-coordinate expression
     * @param yExpression The y-coordinate expression
     */
    public ImageClip(Image image, ExpressionTreeNode xExpression, ExpressionTreeNode yExpression) {
        super(image, xExpression, yExpression);
    }

    /**
     * Evaluates the ImageClip expression at a specific (x, y) coordinate
     *
     * @param x The x-coordinate
     * @param y The y-coordinate
     * @return The RGB color of the clipped image at the specified coordinates
     */
    @Override
    public RGBColor evaluate(double x, double y) {
        // Evaluate the x and y expressions
        RGBColor xColor = xExpression.evaluate(x, y);
        RGBColor yColor = yExpression.evaluate(x, y);

        // Use the red component of each color as the coordinate value
        double xEval = xColor.getRed();
        double yEval = yColor.getRed();

        // Clamp the coordinates to stay within [-1, 1]
        double xClamped = Clamp.clamp(xEval);
        double yClamped = Clamp.clamp(yEval);

        // Evaluate the image at the clamped coordinates
        return image.evaluate(xClamped, yClamped);
    }
}
