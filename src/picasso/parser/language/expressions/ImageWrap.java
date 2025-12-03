package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents an image wrapping expression in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class ImageWrap extends ExpressionTreeNode {

    private Image image;
    private ExpressionTreeNode xExpression;
    private ExpressionTreeNode yExpression;

    /**
     * Constructs an ImageWrap expression with the specified image and coordinate
     * expressions
     *
     * @param image       The image to be wrapped
     * @param xExpression The x-coordinate expression
     * @param yExpression The y-coordinate expression
     */
    public ImageWrap(Image image, ExpressionTreeNode xExpression, ExpressionTreeNode yExpression) {
        this.image = image;
        this.xExpression = xExpression;
        this.yExpression = yExpression;
    }

    /**
     * Evaluates the ImageWrap expression at a specific (x, y) coordinate
     *
     * @param x The x-coordinate
     * @param y The y-coordinate
     * @return The RGB color of the wrapped image at the specified coordinates
     */
    @Override
    public RGBColor evaluate(double x, double y) {
        // Evaluate the x and y expressions
        RGBColor xColor = xExpression.evaluate(x, y);
        RGBColor yColor = yExpression.evaluate(x, y);

        // Use the red component of each color as the coordinate value; they all should
        // be the same
        double xEval = xColor.getRed();
        double yEval = yColor.getRed();

        // Wrap the coordinates to stay within [-1, 1]
        double xWrapped = Wrap.wrap(xEval);
        double yWrapped = Wrap.wrap(yEval);

        // Evaluate the image at the wrapped coordinates
        return image.evaluate(xWrapped, yWrapped);
    }

    /**
     * Returns a string representation of this ImageWrap
     * 
     * @return A string in the format "ImageWrap("filename", xExpression, yExpression)"
     */
    @Override
    public String toString() {
        return "ImageWrap(\"" + image.getFilename() + "\", " + xExpression + ", " + yExpression + ")";
    }

    /**
     * Checks if this ImageWrap equals another object
     * 
     * @param obj the object to compare with
     * @return true if the ImageWraps are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageWrap)) {
            return false;
        }
        ImageWrap other = (ImageWrap) obj;
        return image.equals(other.image)
                && xExpression.equals(other.xExpression)
                && yExpression.equals(other.yExpression);
    }
}
