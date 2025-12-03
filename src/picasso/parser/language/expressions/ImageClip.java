package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents an image clipping expression in the Picasso language
 * 
 * @author Mohamed Soliman
 */
public class ImageClip extends ExpressionTreeNode {

    private Image image;
    private ExpressionTreeNode xExpression;
    private ExpressionTreeNode yExpression;

    /**
     * Constructs an ImageClip expression with the specified image and coordinate
     * expressions
     *
     * @param image       The image to be clipped
     * @param xExpression The x-coordinate expression
     * @param yExpression The y-coordinate expression
     */
    public ImageClip(Image image, ExpressionTreeNode xExpression, ExpressionTreeNode yExpression) {
        this.image = image;
        this.xExpression = xExpression;
        this.yExpression = yExpression;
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

    /**
     * Returns a string representation of this ImageClip
     * 
     * @return A string in the format "ImageClip("filename", xExpression,
     *         yExpression)"
     */
    @Override
    public String toString() {
        return "ImageClip(\"" + image.getFilename() + "\", " + xExpression + ", " + yExpression + ")";
    }

    /**
     * Checks if this ImageClip equals another object
     * 
     * @param obj the object to compare with
     * @return true if the ImageClips are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageClip)) {
            return false;
        }
        ImageClip other = (ImageClip) obj;
        return image.equals(other.image)
                && xExpression.equals(other.xExpression)
                && yExpression.equals(other.yExpression);
    }
}
